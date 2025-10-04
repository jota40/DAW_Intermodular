package pmo.daw.semi.presenter;

import java.util.List;

import pmo.daw.semi.model.entities.Usuario;
import pmo.daw.semi.model.service.UsuarioServiceJava;
import pmo.daw.semi.view.UsuarioViewJavaPresenter;

public class UsuarioPresenterJava {
	private UsuarioViewJavaPresenter usuarioViewJavaPresenter;
	private UsuarioServiceJava usuarioServiceJava;

	public UsuarioPresenterJava(UsuarioViewJavaPresenter usuarioViewJavaPresenter, UsuarioServiceJava usuarioServiceJava) {
	        this.usuarioViewJavaPresenter = usuarioViewJavaPresenter;
	        this.usuarioServiceJava = usuarioServiceJava;
	        this.usuarioViewJavaPresenter.setPresenter(this);
	    }

	public void crearUsuario() {
		String nombre = usuarioViewJavaPresenter.getNombre();
		String email = usuarioViewJavaPresenter.getEmail();
		if (!nombre.isEmpty() && !email.isEmpty()) {
			usuarioServiceJava.crearUsuario(nombre, email);
			listarUsuarios();
		} else {
			usuarioViewJavaPresenter.mostrarMensaje("Nombre y Email son obligatorios");
		}
	}

	public void listarUsuarios() {
		List<Usuario> usuarios = usuarioServiceJava.listarUsuarios();
		StringBuilder sb = new StringBuilder();
		for (Usuario u : usuarios) {
			sb.append(u).append("\n");
		}
		usuarioViewJavaPresenter.mostrarUsuarios(sb.toString());
	}

	public void actualizarUsuario() {
		try {
			int id = Integer.parseInt(usuarioViewJavaPresenter.getId());
			String nombre = usuarioViewJavaPresenter.getNombre();
			String email = usuarioViewJavaPresenter.getEmail();
			usuarioServiceJava.actualizarUsuario(id, nombre, email);
			listarUsuarios();
		} catch (NumberFormatException e) {
			usuarioViewJavaPresenter.mostrarMensaje("ID inválido");
		}
	}

	public void eliminarUsuario() {
		try {
			int id = Integer.parseInt(usuarioViewJavaPresenter.getId());
			usuarioServiceJava.eliminarUsuario(id);
			listarUsuarios();
		} catch (NumberFormatException e) {
			usuarioViewJavaPresenter.mostrarMensaje("ID inválido");
		}
	}
}
