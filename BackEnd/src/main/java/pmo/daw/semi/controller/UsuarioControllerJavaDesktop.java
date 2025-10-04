package pmo.daw.semi.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JOptionPane;

import pmo.daw.semi.model.entities.Usuario;
import pmo.daw.semi.model.service.UsuarioServiceJava;
import pmo.daw.semi.view.UsuarioViewJavaController;

public class UsuarioControllerJavaDesktop {

    private UsuarioServiceJava usuarioServiceJava;
    private UsuarioViewJavaController usuarioViewJavaController;

    public UsuarioControllerJavaDesktop(UsuarioServiceJava usuarioServiceJava, UsuarioViewJavaController usuarioViewJavaController) {
        this.usuarioServiceJava = usuarioServiceJava;
        this.usuarioViewJavaController = usuarioViewJavaController;

        // Asociar eventos usando clases anónimas
        this.usuarioViewJavaController.btnCrear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                crearUsuario();
            }
        });

        this.usuarioViewJavaController.btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                listarUsuarios();
            }
        });

        this.usuarioViewJavaController.btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actualizarUsuario();
            }
        });

        this.usuarioViewJavaController.btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminarUsuario();
            }
        });
    }

    private void crearUsuario() {
        String nombre = usuarioViewJavaController.txtNombre.getText();
        String email = usuarioViewJavaController.txtEmail.getText();
        if (!nombre.isEmpty() && !email.isEmpty()) {
            usuarioServiceJava.crearUsuario(nombre, email);
            listarUsuarios();
        }
    }

    private void listarUsuarios() {
        List<Usuario> usuarios = usuarioServiceJava.listarUsuarios();
        usuarioViewJavaController.areaUsuarios.setText("");
        for (Usuario u : usuarios) {
            usuarioViewJavaController.areaUsuarios.append(u + "\n");
        }
    }

    private void actualizarUsuario() {
        try {
            int id = Integer.parseInt(usuarioViewJavaController.txtId.getText());
            String nombre = usuarioViewJavaController.txtNombre.getText();
            String email = usuarioViewJavaController.txtEmail.getText();
            usuarioServiceJava.actualizarUsuario(id, nombre, email);
            listarUsuarios();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(usuarioViewJavaController, "ID inválido");
        }
    }

    private void eliminarUsuario() {
        try {
            int id = Integer.parseInt(usuarioViewJavaController.txtId.getText());
            usuarioServiceJava.eliminarUsuario(id);
            listarUsuarios();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(usuarioViewJavaController, "ID inválido");
        }
    }
}
