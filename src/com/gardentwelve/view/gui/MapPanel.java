package com.gardentwelve.view.gui;

import com.gardentwelve.model.estructuras.Arista;
import com.gardentwelve.model.estructuras.GrafoParroquias;
import com.gardentwelve.model.estructuras.NodoParroquia;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.JPanel;
import javax.swing.SwingWorker;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MapPanel extends JPanel {

    // Modo tracking (curva Bezier)
    private double progress = 0.0;
    private boolean isError = false;

    // Modo grafo DMQ
    private GrafoParroquias grafoDMQ;
    private List<NodoParroquia> rutaDijkstra;
    private List<NodoParroquia> rutaPendiente;
    private String nombreOrigen = "Iñaquito";
    private String nombreDestinoUI;
    private String destinoPendiente;
    private boolean modoGrafo;

    // Posiciones force-directed
    private Map<String, Point2D.Double> posiciones;
    private boolean layoutCalculado;
    private boolean layoutIniciado;
    private Runnable onLayoutReady;

    // Zoom y pan
    private double zoom = 1.0;
    private double offsetX = 0;
    private double offsetY = 0;
    private Point dragStart;
    private double dragStartOffsetX;
    private double dragStartOffsetY;

    // Layout constants
    private static final int NODE_RADIUS_BASE = 12;
    private static final int PAD = 40;
    private static final double REPULSION = 8000.0;
    private static final double ATTRACTION = 0.01;
    private static final double DAMPING = 0.85;
    private static final int ITERATIONS = 100;

    public MapPanel() {
        setOpaque(false);
        setupMouseListeners();
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                if (modoGrafo && !layoutCalculado && !layoutIniciado && getWidth() > 100 && getHeight() > 100) {
                    iniciarLayoutEnBackground();
                }
            }
        });
    }

    private void setupMouseListeners() {
        MouseAdapter adapter = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (modoGrafo) {
                    dragStart = e.getPoint();
                    dragStartOffsetX = offsetX;
                    dragStartOffsetY = offsetY;
                    setCursor(Cursor.getPredefinedCursor(Cursor.MOVE_CURSOR));
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (modoGrafo) {
                    dragStart = null;
                    setCursor(Cursor.getDefaultCursor());
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (modoGrafo && dragStart != null) {
                    offsetX = dragStartOffsetX + (e.getX() - dragStart.x) / zoom;
                    offsetY = dragStartOffsetY + (e.getY() - dragStart.y) / zoom;
                    repaint();
                }
            }

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                if (modoGrafo) {
                    double factor = e.getWheelRotation() < 0 ? 1.15 : 0.85;
                    zoom *= factor;
                    zoom = Math.max(0.3, Math.min(zoom, 5.0));

                    double mx = e.getX();
                    double my = e.getY();
                    offsetX = mx / zoom - (mx / zoom - offsetX) * factor;
                    offsetY = my / zoom - (my / zoom - offsetY) * factor;
                    repaint();
                }
            }
        };

        addMouseListener(adapter);
        addMouseMotionListener(adapter);
        addMouseWheelListener(adapter);
    }

    public void setProgress(double progress) {
        this.progress = Math.max(0.0, Math.min(1.0, progress));
        repaint();
    }

    public void setError(boolean isError) {
        this.isError = isError;
        repaint();
    }

    public void setOnLayoutReady(Runnable r) {
        this.onLayoutReady = r;
    }

    public boolean isLayoutReady() {
        return layoutCalculado;
    }

    private void iniciarLayoutEnBackground() {
        if (layoutIniciado || layoutCalculado) return;
        layoutIniciado = true;

        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() {
                calcularForceDirectedLayout();
                return null;
            }

            @Override
            protected void done() {
                layoutCalculado = true;
                // Apply pending route if any
                if (rutaPendiente != null && destinoPendiente != null) {
                    rutaDijkstra = rutaPendiente;
                    nombreDestinoUI = destinoPendiente;
                    rutaPendiente = null;
                    destinoPendiente = null;
                }
                if (onLayoutReady != null) {
                    onLayoutReady.run();
                }
                repaint();
            }
        };
        worker.execute();
    }

    public void setGrafo(GrafoParroquias grafo) {
        this.grafoDMQ = grafo;
        this.modoGrafo = true;
        this.layoutCalculado = false;
        this.layoutIniciado = false;
        if (isDisplayable() && getWidth() > 100 && getHeight() > 100) {
            iniciarLayoutEnBackground();
        }
        repaint();
    }

    public void setRutaDijkstra(List<NodoParroquia> ruta, String destino) {
        this.modoGrafo = true;
        this.progress = 0.0;

        if (!layoutCalculado && grafoDMQ != null) {
            // Store route for later application when layout is done
            this.rutaPendiente = ruta;
            this.destinoPendiente = destino;
            if (!layoutIniciado) {
                iniciarLayoutEnBackground();
            }
            repaint();
            return;
        }

        this.rutaDijkstra = ruta;
        this.nombreDestinoUI = destino;
        repaint();
    }

    public void limpiarRuta() {
        this.rutaDijkstra = null;
        this.rutaPendiente = null;
        this.destinoPendiente = null;
        this.nombreDestinoUI = null;
        this.progress = 0.0;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (isError) return;

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        if (modoGrafo && grafoDMQ != null && layoutCalculado) {
            paintGrafo(g2);
        } else if (modoGrafo && grafoDMQ != null && !layoutCalculado) {
            // Layout still being calculated — draw loading state
            g2.setFont(GardenTheme.FONT_REGULAR.deriveFont(14f));
            g2.setColor(GardenTheme.COLOR_TEXTO_SECUNDARIO);
            g2.drawString("Calculando distribucion del mapa DMQ...", 30, getHeight() / 2);
        } else {
            paintCurvaTracking(g2);
        }

        g2.dispose();
    }

    // ===================== FUERZA DIRECTA =====================

    private void calcularForceDirectedLayout() {
        List<NodoParroquia> nodos = grafoDMQ.getTodosNodos();
        posiciones = new HashMap<>();
        Map<String, Point2D.Double> velocidades = new HashMap<>();

        int w = getWidth() > 100 ? getWidth() : 800;
        int h = getHeight() > 100 ? getHeight() : 600;
        double areaW = w - 2.0 * PAD;
        double areaH = h - 2.0 * PAD;

        // Inicializar posiciones con las coordenadas existentes + ruido
        for (NodoParroquia n : nodos) {
            double x = PAD + n.getX() * areaW + (Math.random() - 0.5) * 30;
            double y = PAD + n.getY() * areaH + (Math.random() - 0.5) * 30;
            posiciones.put(n.getNombre(), new Point2D.Double(x, y));
            velocidades.put(n.getNombre(), new Point2D.Double(0, 0));
        }

        Set<String> aristasSet = new HashSet<>();
        for (NodoParroquia n : nodos) {
            for (Arista a : n.getAdyacentes()) {
                String k1 = n.getNombre() + "|" + a.getDestino().getNombre();
                String k2 = a.getDestino().getNombre() + "|" + n.getNombre();
                if (!aristasSet.contains(k1) && !aristasSet.contains(k2)) {
                    aristasSet.add(k1);
                }
            }
        }

        for (int iter = 0; iter < ITERATIONS; iter++) {
            double temp = 1.0 - iter / (double) ITERATIONS;

            for (NodoParroquia n : nodos) {
                Point2D.Double pn = posiciones.get(n.getNombre());
                double fx = 0, fy = 0;

                if (pn == null) continue;

                // Repulsion
                for (NodoParroquia m : nodos) {
                    if (n.equals(m)) continue;
                    Point2D.Double pm = posiciones.get(m.getNombre());
                    if (pm == null) continue;

                    double dx = pn.x - pm.x;
                    double dy = pn.y - pm.y;
                    double d2 = dx * dx + dy * dy;
                    if (d2 < 1) d2 = 1;

                    double force = REPULSION / d2;
                    fx += force * dx / Math.sqrt(d2);
                    fy += force * dy / Math.sqrt(d2);
                }

                // Attraccion
                for (Arista arista : n.getAdyacentes()) {
                    Point2D.Double pm = posiciones.get(arista.getDestino().getNombre());
                    if (pm == null) continue;

                    double dx = pm.x - pn.x;
                    double dy = pm.y - pn.y;
                    double d = Math.sqrt(dx * dx + dy * dy);
                    if (d < 1) d = 1;

                    double force = ATTRACTION * (d - 150);
                    fx += force * dx / d;
                    fy += force * dy / d;
                }

                // Actualizar velocidad con damping
                Point2D.Double v = velocidades.get(n.getNombre());
                v.x = (v.x + fx) * DAMPING;
                v.y = (v.y + fy) * DAMPING;

                // Actualizar posicion
                pn.x += v.x * temp;
                pn.y += v.y * temp;
            }
        }

        // Centrar y escalar a la ventana
        double minX = Double.MAX_VALUE, maxX = -Double.MAX_VALUE;
        double minY = Double.MAX_VALUE, maxY = -Double.MAX_VALUE;
        for (Point2D.Double p : posiciones.values()) {
            minX = Math.min(minX, p.x);
            maxX = Math.max(maxX, p.x);
            minY = Math.min(minY, p.y);
            maxY = Math.max(maxY, p.y);
        }

        double rangeX = maxX - minX;
        double rangeY = maxY - minY;
        if (rangeX < 1) rangeX = 1;
        if (rangeY < 1) rangeY = 1;

        double margin = 80;
        double scaleX = (w - 2 * margin) / rangeX;
        double scaleY = (h - 2 * margin) / rangeY;
        double s = Math.min(scaleX, scaleY);

        for (NodoParroquia n : nodos) {
            Point2D.Double p = posiciones.get(n.getNombre());
            if (p == null) continue;
            p.x = margin + (p.x - minX) * s + (w - 2 * margin - (maxX - minX) * s) / 2;
            p.y = margin + (p.y - minY) * s + (h - 2 * margin - (maxY - minY) * s) / 2;
        }

        layoutCalculado = true;
    }

    // ===================== PINTAR GRAFO =====================

    private void paintGrafo(Graphics2D g2) {
        g2.translate(offsetX * zoom, offsetY * zoom);
        g2.scale(zoom, zoom);

        List<NodoParroquia> todos = grafoDMQ.getTodosNodos();
        int nodeRadius = (int) (NODE_RADIUS_BASE / Math.sqrt(zoom));
        if (nodeRadius < 4) nodeRadius = 4;

        Set<String> nodosEnRuta = new HashSet<>();
        Set<String> aristasEnRuta = new HashSet<>();
        if (rutaDijkstra != null && rutaDijkstra.size() >= 2) {
            for (NodoParroquia n : rutaDijkstra) {
                nodosEnRuta.add(n.getNombre());
            }
            for (int i = 0; i < rutaDijkstra.size() - 1; i++) {
                String k1 = rutaDijkstra.get(i).getNombre() + "|" + rutaDijkstra.get(i + 1).getNombre();
                String k2 = rutaDijkstra.get(i + 1).getNombre() + "|" + rutaDijkstra.get(i).getNombre();
                aristasEnRuta.add(k1);
                aristasEnRuta.add(k2);
            }
        }

        // 1. Aristas
        Set<String> dibujadas = new HashSet<>();
        for (NodoParroquia nodo : todos) {
            Point2D.Double p1 = posiciones.get(nodo.getNombre());
            if (p1 == null) continue;

            for (Arista arista : nodo.getAdyacentes()) {
                String k1 = nodo.getNombre() + "|" + arista.getDestino().getNombre();
                String k2 = arista.getDestino().getNombre() + "|" + nodo.getNombre();
                if (dibujadas.contains(k1) || dibujadas.contains(k2)) continue;
                dibujadas.add(k1);

                Point2D.Double p2 = posiciones.get(arista.getDestino().getNombre());
                if (p2 == null) continue;

                boolean esRuta = aristasEnRuta.contains(k1) || aristasEnRuta.contains(k2);

                if (esRuta) {
                    g2.setStroke(new BasicStroke(3.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
                    g2.draw(new Line2D.Double(p1.x, p1.y, p2.x, p2.y));

                    // Peso
                    double mx = (p1.x + p2.x) / 2;
                    double my = (p1.y + p2.y) / 2;
                    g2.setFont(GardenTheme.FONT_REGULAR.deriveFont(10f));
                    g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
                    g2.drawString(arista.getPesoMinutos() + "'", (int) mx + 5, (int) my - 5);
                } else {
                    g2.setStroke(new BasicStroke(1.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.setColor(GardenTheme.COLOR_RUTA_INACTIVA);
                    g2.draw(new Line2D.Double(p1.x, p1.y, p2.x, p2.y));
                }
            }
        }

        // 2. Nodos
        Map<String, Point2D.Double> labelPositions = new HashMap<>();

        for (NodoParroquia nodo : todos) {
            Point2D.Double p = posiciones.get(nodo.getNombre());
            if (p == null) continue;

            boolean enRuta = nodosEnRuta.contains(nodo.getNombre());
            boolean esOrigen = nodo.getNombre().equals(nombreOrigen);
            boolean esDestino = nodo.getNombre().equals(nombreDestinoUI);

            if (esOrigen) {
                g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
                g2.fillOval((int) p.x - nodeRadius - 4, (int) p.y - nodeRadius - 4,
                        (nodeRadius + 4) * 2, (nodeRadius + 4) * 2);
                g2.setColor(GardenTheme.COLOR_FONDO_TARJETAS);
                g2.fillOval((int) p.x - nodeRadius, (int) p.y - nodeRadius,
                        nodeRadius * 2, nodeRadius * 2);
                g2.setStroke(new BasicStroke(3));
                g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
                g2.drawOval((int) p.x - nodeRadius, (int) p.y - nodeRadius,
                        nodeRadius * 2, nodeRadius * 2);
            } else if (esDestino) {
                g2.setColor(GardenTheme.COLOR_ROJO_ERROR);
                g2.fillOval((int) p.x - nodeRadius - 3, (int) p.y - nodeRadius - 3,
                        (nodeRadius + 3) * 2, (nodeRadius + 3) * 2);
                g2.setColor(GardenTheme.COLOR_FONDO_TARJETAS);
                g2.fillOval((int) p.x - nodeRadius, (int) p.y - nodeRadius,
                        nodeRadius * 2, nodeRadius * 2);
                g2.setStroke(new BasicStroke(3));
                g2.setColor(GardenTheme.COLOR_ROJO_ERROR);
                g2.drawOval((int) p.x - nodeRadius, (int) p.y - nodeRadius,
                        nodeRadius * 2, nodeRadius * 2);
                g2.fillOval((int) p.x - 4, (int) p.y - 4, 8, 8);
            } else if (enRuta) {
                g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
                g2.fillOval((int) p.x - nodeRadius, (int) p.y - nodeRadius,
                        nodeRadius * 2, nodeRadius * 2);
                g2.setStroke(new BasicStroke(2));
                g2.setColor(GardenTheme.COLOR_VERDE_OSCURO);
                g2.drawOval((int) p.x - nodeRadius, (int) p.y - nodeRadius,
                        nodeRadius * 2, nodeRadius * 2);
            } else {
                g2.setColor(GardenTheme.COLOR_RUTA_INACTIVA);
                g2.fillOval((int) p.x - nodeRadius, (int) p.y - nodeRadius,
                        nodeRadius * 2, nodeRadius * 2);
                g2.setStroke(new BasicStroke(1));
                g2.setColor(GardenTheme.COLOR_TEXTO_SECUNDARIO);
                g2.drawOval((int) p.x - nodeRadius, (int) p.y - nodeRadius,
                        nodeRadius * 2, nodeRadius * 2);
            }

            labelPositions.put(nodo.getNombre(), p);
        }

        // 3. Labels con anti-colision
        if (zoom > 0.4) {
            g2.setFont(GardenTheme.FONT_REGULAR.deriveFont(Math.max(9f, 11f / (float) Math.sqrt(zoom))));
            FontMetrics fm = g2.getFontMetrics();

            Map<Point2D.Double, String> placed = new HashMap<>();
            for (NodoParroquia nodo : todos) {
                Point2D.Double p = labelPositions.get(nodo.getNombre());
                if (p == null) continue;

                String label = nodo.getNombre();
                int tw = fm.stringWidth(label);
                int lx = (int) p.x - tw / 2;
                int ly = (int) p.y + nodeRadius + 5 + fm.getAscent();

                // Intentar 4 posiciones para evitar colision
                int[][] offsets = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};
                boolean colision = true;
                for (int[] off : offsets) {
                    int tx = (int) p.x + off[0] * (nodeRadius + 4) - (off[0] != 0 ? 0 : tw / 2);
                    int ty = (int) p.y + off[1] * (nodeRadius + 4 + fm.getAscent()) + fm.getAscent();
                    if (off[0] == 1) tx = (int) p.x + nodeRadius + 4;
                    if (off[0] == -1) tx = (int) p.x - nodeRadius - 4 - tw;
                    if (off[1] == -1) ty = (int) p.y - nodeRadius - 4;
                    if (off[1] == 1) ty = (int) p.y + nodeRadius + 4 + fm.getAscent();

                    boolean ok = true;
                    for (Point2D.Double placedP : placed.keySet()) {
                        String placedLabel = placed.get(placedP);
                        int ptw = fm.stringWidth(placedLabel);
                        if (Math.abs(tx - placedP.x) < (tw + ptw) / 2 + 8 &&
                            Math.abs(ty - placedP.y) < fm.getAscent() + 4) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) {
                        lx = tx;
                        ly = ty;
                        colision = false;
                        break;
                    }
                }

                boolean enRuta = nodosEnRuta.contains(nodo.getNombre());
                g2.setColor(enRuta ? GardenTheme.COLOR_TEXTO_PRINCIPAL : GardenTheme.COLOR_TEXTO_SECUNDARIO);
                g2.drawString(label, lx, ly);
                placed.put(new Point2D.Double(lx, ly), label);
            }
        }

        // 4. Vehiculo animado sobre la ruta
        if (rutaDijkstra != null && rutaDijkstra.size() >= 2 && progress > 0) {
            Point2D.Double pos = getPosicionEnRuta(progress);
            if (pos != null) {
                int vx = (int) pos.x;
                int vy = (int) pos.y;
                int vs = Math.max(12, (int) (16 / Math.sqrt(zoom)));

                g2.setColor(Color.WHITE);
                g2.fillRoundRect(vx - vs, vy - vs / 2, vs * 2, vs, vs / 2, vs / 2);
                g2.setStroke(new BasicStroke(1.5f));
                g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
                g2.drawRoundRect(vx - vs, vy - vs / 2, vs * 2, vs, vs / 2, vs / 2);

                g2.setFont(GardenTheme.FONT_BOLD.deriveFont(Math.max(9f, 11f / (float) Math.sqrt(zoom))));
                g2.setColor(GardenTheme.COLOR_TEXTO_SECUNDARIO);
                g2.drawString("Unidad GT-01", vx - vs - 20, vy - vs);
            }
        }

        // 5. Leyenda
        if (zoom > 0.3) {
            int legendX = 10;
            int legendY = (int) (getHeight() / zoom) - 80;
            g2.setFont(GardenTheme.FONT_REGULAR.deriveFont(10f));

            g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
            g2.fillOval(legendX, legendY, 8, 8);
            g2.setColor(GardenTheme.COLOR_TEXTO_SECUNDARIO);
            g2.drawString("Ruta Dijkstra", legendX + 12, legendY + 8);

            g2.setColor(GardenTheme.COLOR_RUTA_INACTIVA);
            g2.fillOval(legendX, legendY + 15, 8, 8);
            g2.setColor(GardenTheme.COLOR_TEXTO_SECUNDARIO);
            g2.drawString("Otras parroquias", legendX + 12, legendY + 23);
        }
    }

    private Point2D.Double getPosicionEnRuta(double t) {
        if (rutaDijkstra == null || rutaDijkstra.size() < 2) return null;

        List<Point2D.Double> puntos = new ArrayList<>();
        double[] distancias = new double[rutaDijkstra.size()];
        double totalDist = 0;

        for (int i = 0; i < rutaDijkstra.size(); i++) {
            Point2D.Double p = posiciones.get(rutaDijkstra.get(i).getNombre());
            if (p == null) return null;
            puntos.add(p);

            if (i > 0) {
                double dx = puntos.get(i).x - puntos.get(i - 1).x;
                double dy = puntos.get(i).y - puntos.get(i - 1).y;
                totalDist += Math.sqrt(dx * dx + dy * dy);
                distancias[i] = totalDist;
            }
        }

        t = Math.max(0, Math.min(1, t));
        double targetDist = t * totalDist;

        for (int i = 1; i < rutaDijkstra.size(); i++) {
            if (targetDist <= distancias[i]) {
                double prevDist = distancias[i - 1];
                double segLen = distancias[i] - prevDist;
                double segT = segLen > 0 ? (targetDist - prevDist) / segLen : 0;

                double x = puntos.get(i - 1).x + (puntos.get(i).x - puntos.get(i - 1).x) * segT;
                double y = puntos.get(i - 1).y + (puntos.get(i).y - puntos.get(i - 1).y) * segT;
                return new Point2D.Double(x, y);
            }
        }

        return puntos.get(puntos.size() - 1);
    }

    // ===================== MODO TRACKING ANTIGUO =====================

    private void paintCurvaTracking(Graphics2D g2) {
        int w = getWidth();
        int h = getHeight();

        Point p0 = new Point(w / 4, h - 100);
        Point p1 = new Point(w / 2, h - 100);
        Point p2 = new Point(w / 2, 100);
        Point p3 = new Point(w - 50, 100);

        Path2D.Double fullPath = new Path2D.Double();
        fullPath.moveTo(p0.x, p0.y);
        fullPath.curveTo(p1.x, p1.y, p2.x, p2.y, p3.x, p3.y);

        g2.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(GardenTheme.COLOR_RUTA_INACTIVA);
        g2.draw(fullPath);

        if (progress > 0) {
            Path2D.Double activePath = new Path2D.Double();
            activePath.moveTo(p0.x, p0.y);

            int segments = 100;
            int drawSegments = (int) (segments * progress);
            Point currentPos = new Point(p0.x, p0.y);

            for (int i = 1; i <= drawSegments; i++) {
                double t = i / (double) segments;
                double x = Math.pow(1 - t, 3) * p0.x + 3 * Math.pow(1 - t, 2) * t * p1.x + 3 * (1 - t) * Math.pow(t, 2) * p2.x + Math.pow(t, 3) * p3.x;
                double y = Math.pow(1 - t, 3) * p0.y + 3 * Math.pow(1 - t, 2) * t * p1.y + 3 * (1 - t) * Math.pow(t, 2) * p2.y + Math.pow(t, 3) * p3.y;
                activePath.lineTo(x, y);
                currentPos.setLocation(x, y);
            }

            float[] dash = {15.0f, 10.0f};
            g2.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 0, dash, 0));
            g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
            g2.draw(activePath);

            g2.setColor(Color.WHITE);
            g2.fillRoundRect(currentPos.x - 15, currentPos.y - 10, 30, 20, 8, 8);

            g2.setFont(GardenTheme.FONT_BOLD);
            g2.drawString("Unidad AB-123", currentPos.x - 40, currentPos.y - 15);
        }

        g2.setColor(GardenTheme.COLOR_FONDO_PRINCIPAL);
        g2.fillOval(p0.x - 10, p0.y - 10, 20, 20);
        g2.setStroke(new BasicStroke(4));
        g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        g2.drawOval(p0.x - 10, p0.y - 10, 20, 20);
        g2.drawString("Almacén", p0.x - 20, p0.y + 25);

        g2.setColor(GardenTheme.COLOR_FONDO_PRINCIPAL);
        g2.fillOval(p3.x - 10, p3.y - 10, 20, 20);
        g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        g2.drawOval(p3.x - 10, p3.y - 10, 20, 20);
        g2.fillOval(p3.x - 4, p3.y - 4, 8, 8);

        g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        g2.fillRoundRect(p3.x - 30, p3.y + 15, 80, 25, 10, 10);
        g2.setColor(GardenTheme.COLOR_FONDO_PRINCIPAL);
        g2.drawString("Destino Final", p3.x - 22, p3.y + 32);
    }
}