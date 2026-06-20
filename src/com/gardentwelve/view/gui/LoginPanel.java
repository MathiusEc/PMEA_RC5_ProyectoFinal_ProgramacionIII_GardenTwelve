package com.gardentwelve.view.gui;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Rol;
import com.gardentwelve.model.Usuario;
import com.gardentwelve.view.gui.components.GardenButton;
import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.function.Consumer;

public class LoginPanel extends JPanel {

    private final AppModel model;
    private final Consumer<Usuario> onLoginSuccess;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JLabel lblError;

    public LoginPanel(AppModel model, Consumer<Usuario> onLoginSuccess) {
        this.model = model;
        this.onLoginSuccess = onLoginSuccess;
        setLayout(new BorderLayout());
        setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);

        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        centerWrapper.setOpaque(false);

        GardenCard loginCard = new GardenCard(20);
        loginCard.setPreferredSize(new Dimension(400, 350));
        loginCard.setMaximumSize(new Dimension(400, 350));
        loginCard.setLayout(new BoxLayout(loginCard, BoxLayout.Y_AXIS));
        loginCard.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel logoLabel = new JLabel("GardenTwelve");
        logoLabel.setFont(GardenTheme.FONT_TITLE);
        logoLabel.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        logoLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Sistema Integrado de Gestion Logistica");
        subtitleLabel.setFont(GardenTheme.FONT_REGULAR);
        subtitleLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        subtitleLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel userLabel = new JLabel("Usuario");
        userLabel.setFont(GardenTheme.FONT_BOLD);
        userLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        userLabel.setAlignmentX(LEFT_ALIGNMENT);

        txtUsername = new JTextField();
        txtUsername.setFont(GardenTheme.FONT_REGULAR);
        txtUsername.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        txtUsername.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        txtUsername.setCaretColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        txtUsername.setMaximumSize(new Dimension(340, 35));
        txtUsername.setAlignmentX(LEFT_ALIGNMENT);

        JLabel passLabel = new JLabel("Contrasena");
        passLabel.setFont(GardenTheme.FONT_BOLD);
        passLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        passLabel.setAlignmentX(LEFT_ALIGNMENT);

        txtPassword = new JPasswordField();
        txtPassword.setFont(GardenTheme.FONT_REGULAR);
        txtPassword.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        txtPassword.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        txtPassword.setCaretColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        txtPassword.setMaximumSize(new Dimension(340, 35));
        txtPassword.setAlignmentX(LEFT_ALIGNMENT);

        lblError = new JLabel(" ");
        lblError.setFont(GardenTheme.FONT_REGULAR);
        lblError.setForeground(GardenTheme.COLOR_ROJO_ERROR);
        lblError.setAlignmentX(CENTER_ALIGNMENT);

        GardenButton btnLogin = new GardenButton("Iniciar Sesion");
        btnLogin.setPreferredSize(new Dimension(340, 40));
        btnLogin.setMaximumSize(new Dimension(340, 40));
        btnLogin.setAlignmentX(CENTER_ALIGNMENT);
        btnLogin.addActionListener(e -> intentarLogin());

        loginCard.add(logoLabel);
        loginCard.add(Box.createVerticalStrut(5));
        loginCard.add(subtitleLabel);
        loginCard.add(Box.createVerticalStrut(25));
        loginCard.add(userLabel);
        loginCard.add(Box.createVerticalStrut(5));
        loginCard.add(txtUsername);
        loginCard.add(Box.createVerticalStrut(15));
        loginCard.add(passLabel);
        loginCard.add(Box.createVerticalStrut(5));
        loginCard.add(txtPassword);
        loginCard.add(Box.createVerticalStrut(15));
        loginCard.add(lblError);
        loginCard.add(Box.createVerticalStrut(10));
        loginCard.add(btnLogin);

        centerWrapper.add(loginCard);
        add(centerWrapper, BorderLayout.CENTER);

        JPanel hintPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        hintPanel.setOpaque(false);
        JLabel hintLabel = new JLabel("Demo: admin/admin | cliente1/1234 | repartidor1/5678");
        hintLabel.setFont(GardenTheme.FONT_REGULAR);
        hintLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        hintPanel.add(hintLabel);
        add(hintPanel, BorderLayout.SOUTH);
    }

    private void intentarLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            lblError.setText("Complete todos los campos");
            return;
        }

        Usuario usuario = model.getListaUsuarios().autenticar(username, password);
        if (usuario == null) {
            lblError.setText("Credenciales incorrectas");
            txtPassword.setText("");
            return;
        }

        lblError.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        lblError.setText("Bienvenido, " + usuario.getUsername());
        onLoginSuccess.accept(usuario);
    }
}
