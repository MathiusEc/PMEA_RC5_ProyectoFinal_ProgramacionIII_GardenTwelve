package com.gardentwelve.model;

import java.util.Objects;

public class Usuario {
    private String username;
    private String password;
    private Rol rol;
    private String cedulaAsociada;

    public Usuario() {
    }

    public Usuario(String username, String password, Rol rol, String cedulaAsociada) {
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.cedulaAsociada = cedulaAsociada;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public String getCedulaAsociada() {
        return cedulaAsociada;
    }

    public void setCedulaAsociada(String cedulaAsociada) {
        this.cedulaAsociada = cedulaAsociada;
    }

    public boolean validarCredenciales(String user, String pass) {
        return this.username.equals(user) && this.password.equals(pass);
    }

    @Override
    public String toString() {
        return "Usuario{" + username + ", rol=" + rol + ", cedulaAsociada=" + cedulaAsociada + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario usuario)) return false;
        return Objects.equals(username, usuario.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username);
    }
}
