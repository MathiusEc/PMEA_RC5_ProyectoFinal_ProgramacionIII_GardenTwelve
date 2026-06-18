package com.gardentwelve.view.gui.cliente;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;

public class ClienteNotificacionPanel extends JPanel {

    private final AppModel model;
    private final Cliente cliente;
    private JPanel notificacionesContainer;

    public ClienteNotificacionPanel(AppModel model, Cliente cliente) {
        this.model = model;
        this.cliente = cliente;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Notificaciones");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setOpaque(false);

        notificacionesContainer = new JPanel();
        notificacionesContainer.setLayout(new BoxLayout(notificacionesContainer, BoxLayout.Y_AXIS));
        notificacionesContainer.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(notificacionesContainer);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        contentPanel.add(scrollPane, BorderLayout.CENTER);
        add(contentPanel, BorderLayout.CENTER);

        actualizar();
    }

    public void actualizar() {
        notificacionesContainer.removeAll();

        List<Envio> enviosCliente = obtenerEnviosCliente();
        boolean tieneNotificaciones = false;

        for (Envio e : enviosCliente) {
            if (e.getEstado() == EstadoEnvio.EN_DESTINO || e.getEstado() == EstadoEnvio.ENTREGADO) {
                GardenCard notifCard = crearNotificacionCard(e);
                notificacionesContainer.add(notifCard);
                notificacionesContainer.add(Box.createVerticalStrut(10));
                tieneNotificaciones = true;
            }
        }

        if (!tieneNotificaciones) {
            JLabel lblSinNotif = new JLabel("No tienes notificaciones nuevas");
            lblSinNotif.setFont(GardenTheme.FONT_SUBTITLE);
            lblSinNotif.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
            lblSinNotif.setAlignmentX(CENTER_ALIGNMENT);
            notificacionesContainer.add(Box.createVerticalStrut(50));
            notificacionesContainer.add(lblSinNotif);
        }

        notificacionesContainer.revalidate();
        notificacionesContainer.repaint();
    }

    private GardenCard crearNotificacionCard(Envio envio) {
        GardenCard card = new GardenCard(15);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        card.setMaximumSize(new Dimension(600, 120));

        String titulo = "";
        String mensaje = "";
        String color = "";

        if (envio.getEstado() == EstadoEnvio.EN_DESTINO) {
            titulo = "Tu paquete esta en destino";
            mensaje = "El envio " + envio.getCodigoGuia() + " ha llegado a tu zona. Preparate para recibirlo.";
            color = "VERDE";
        } else if (envio.getEstado() == EstadoEnvio.ENTREGADO) {
            titulo = "Paquete entregado";
            mensaje = "El envio " + envio.getCodigoGuia() + " fue entregado exitosamente el " + DateUtils.format(envio.getFechaEntrega());
            color = "VERDE";
        }

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(GardenTheme.FONT_BOLD);
        lblTitulo.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        lblTitulo.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblMensaje = new JLabel("<html>" + mensaje + "</html>");
        lblMensaje.setFont(GardenTheme.FONT_REGULAR);
        lblMensaje.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        lblMensaje.setAlignmentX(LEFT_ALIGNMENT);

        card.add(lblTitulo);
        card.add(Box.createVerticalStrut(8));
        card.add(lblMensaje);

        return card;
    }

    private List<Envio> obtenerEnviosCliente() {
        List<Envio> enviosCliente = new java.util.ArrayList<>();
        List<Envio> todosEnvios = model.getCola().listarTodos();

        for (Envio e : todosEnvios) {
            if (e.getCliente() != null && e.getCliente().getCedula().equals(cliente.getCedula())) {
                enviosCliente.add(e);
            }
        }

        return enviosCliente;
    }
}
