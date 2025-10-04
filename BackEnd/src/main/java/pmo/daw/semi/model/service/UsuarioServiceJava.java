package pmo.daw.semi.model.service;

import java.util.List;

import pmo.daw.semi.model.entities.Usuario;
import pmo.daw.semi.model.repository.IUsuarioRepository;
import pmo.daw.semi.model.repository.UsuarioRepositoryJava;

public class UsuarioServiceJava {
	private IUsuarioRepository<Usuario> usuarioRepository = new UsuarioRepositoryJava();

	public void crearUsuario(String nombre, String email) {
		usuarioRepository.update(new Usuario(0, nombre, email));
	}

	public List<Usuario> listarUsuarios() {
		return usuarioRepository.findAll();
	}

	public Usuario buscarUsuario(int id) {
		return usuarioRepository.findById(id);
	}

	public void actualizarUsuario(int id, String nombre, String email) {
		usuarioRepository.update(new Usuario(id, nombre, email));
	}

	public void eliminarUsuario(int id) {
		usuarioRepository.delete(id);
	}
}
