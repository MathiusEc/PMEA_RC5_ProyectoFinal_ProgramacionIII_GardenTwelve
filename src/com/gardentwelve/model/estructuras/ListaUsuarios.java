package com.gardentwelve.model.estructuras;

import com.gardentwelve.model.Rol;
import com.gardentwelve.model.Usuario;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ListaUsuarios {
    private HashMap<String, Usuario> usuariosPorUsername;
    private ArrayList<Usuario> listaUsuarios;

    public ListaUsuarios() {
        this.usuariosPorUsername = new HashMap<>();
        this.listaUsuarios = new ArrayList<>();
    }

    public void registrarUsuario(Usuario usuario) {
        usuariosPorUsername.put(usuario.getUsername(), usuario);
        listaUsuarios.add(usuario);
    }

    public Usuario buscarPorUsername(String username) {
        return usuariosPorUsername.get(username);
    }

    public Usuario autenticar(String username, String password) {
        Usuario usuario = usuariosPorUsername.get(username);
        if (usuario != null && usuario.validarCredenciales(username, password)) {
            return usuario;
        }
        return null;
    }

    public List<Usuario> listarUsuarios() {
        return listaUsuarios;
    }

    public List<Usuario> listarPorRol(Rol rol) {
        List<Usuario> filtrados = new ArrayList<>();
        for (Usuario u : listaUsuarios) {
            if (u.getRol() == rol) {
                filtrados.add(u);
            }
        }
        return filtrados;
    }

    public boolean eliminarUsuario(String username) {
        Usuario usuario = usuariosPorUsername.remove(username);
        if (usuario != null) {
            listaUsuarios.remove(usuario);
            return true;
        }
        return false;
    }

    public boolean existeUsername(String username) {
        return usuariosPorUsername.containsKey(username);
    }

    public void limpiar() {
        usuariosPorUsername.clear();
        listaUsuarios.clear();
    }

    public int getTotalUsuarios() {
        return listaUsuarios.size();
    }
}
