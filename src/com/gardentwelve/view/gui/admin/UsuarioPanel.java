package com.gardentwelve.view.gui.admin;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Rol;
import com.gardentwelve.model.Usuario;
import com.gardentwelve.view.gui.components.ConfirmationDialog;
import com.gardentwelve.view.gui.components.EntityFormDialog;
import com.gardentwelve.view.gui.components.EntityTable;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import java.awt.*;

public class UsuarioPanel extends JPanel {

    private final AppModel model;
    private final EntityTable tabla;
    private Runnable onSave;

    public void setOnSave(Runnable onSave) { this.onSave = onSave; }

    private void guardar() { if (onSave != null) onSave.run(); }

    public UsuarioPanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Gestion de Usuarios");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        tabla = new EntityTable(new String[]{"Usuario", "Rol", "Cedula Asociada"});
        tabla.agregarBoton("Agregar", this::agregarUsuario);
        tabla.agregarBoton("Eliminar", this::eliminarUsuario);
        tabla.setOnRefrescar(this::actualizarTabla);

        add(tabla, BorderLayout.CENTER);
        actualizarTabla();
    }

    private void agregarUsuario() {
        EntityFormDialog.FieldDef[] campos = {
                new EntityFormDialog.FieldDef("Username", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Password", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Rol", EntityFormDialog.TipoCampo.COMBO,
                        new String[]{"CLIENTE", "REPARTIDOR", "ADMIN"}),
                new EntityFormDialog.FieldDef("Cedula Asociada", EntityFormDialog.TipoCampo.TEXT)
        };

        EntityFormDialog.Resultado r = EntityFormDialog.mostrar(this, "Crear Usuario", campos);
        if (r != null && r.aceptado) {
            try {
                String username = r.valores.get("Username").trim();
                if (model.getListaUsuarios().existeUsername(username)) {
                    ToastNotification.mostrar(this, "Ya existe un usuario con ese nombre",
                            ToastNotification.Tipo.ERROR);
                    return;
                }

                Rol rol = Rol.valueOf(r.valores.get("Rol"));
                String cedula = r.valores.get("Cedula Asociada").trim();

                if (rol == Rol.CLIENTE && model.getListaClientes().buscarPorCedula(cedula) == null) {
                    ToastNotification.mostrar(this, "Cliente no encontrado con esa cedula",
                            ToastNotification.Tipo.ERROR);
                    return;
                }
                if (rol == Rol.REPARTIDOR && model.getListaRepartidores().buscarPorCedula(cedula) == null) {
                    ToastNotification.mostrar(this, "Repartidor no encontrado con esa cedula",
                            ToastNotification.Tipo.ERROR);
                    return;
                }

                Usuario usuario = new Usuario(
                        username,
                        r.valores.get("Password"),
                        rol,
                        cedula);
                model.getListaUsuarios().registrarUsuario(usuario);
                actualizarTabla();
                guardar();
                ToastNotification.mostrar(this, "Usuario creado exitosamente",
                        ToastNotification.Tipo.SUCCESS);
            } catch (IllegalArgumentException e) {
                ToastNotification.mostrar(this, e.getMessage(), ToastNotification.Tipo.ERROR);
            }
        }
    }

    private void eliminarUsuario() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un usuario", ToastNotification.Tipo.WARNING);
            return;
        }

        String username = (String) tabla.getValor(fila, 0);
        if ("admin".equals(username)) {
            ToastNotification.mostrar(this, "No se puede eliminar el usuario admin por defecto",
                    ToastNotification.Tipo.WARNING);
            return;
        }

        if (ConfirmationDialog.confirmarEliminacion(this, "al usuario " + username)) {
            model.getListaUsuarios().eliminarUsuario(username);
            actualizarTabla();
            guardar();
            ToastNotification.mostrar(this, "Usuario eliminado", ToastNotification.Tipo.SUCCESS);
        }
    }

    public void actualizarTabla() {
        tabla.limpiar();
        for (Usuario u : model.getListaUsuarios().listarUsuarios()) {
            tabla.agregarFila(new Object[]{
                    u.getUsername(),
                    u.getRol().getDescripcion(),
                    u.getCedulaAsociada()
            });
        }
    }
}
