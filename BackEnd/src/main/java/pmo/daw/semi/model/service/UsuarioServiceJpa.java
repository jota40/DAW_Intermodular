package pmo.daw.semi.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import pmo.daw.semi.model.entities.Usuario;
import pmo.daw.semi.model.repository.UsuarioRepositoryJpa;

@Service
public class UsuarioServiceJpa {

    private final UsuarioRepositoryJpa usuarioRepositoryJPA;

    public UsuarioServiceJpa(UsuarioRepositoryJpa usuarioRepositoryJPA) {
        this.usuarioRepositoryJPA = usuarioRepositoryJPA;
    }

    public List<Usuario> listar() {
        return usuarioRepositoryJPA.findAll();
    }

    public Usuario buscar(Integer id) {
        return usuarioRepositoryJPA.findById(id).orElse(null);
    }

    public Usuario guardar(Usuario usuario) {
        return usuarioRepositoryJPA.save(usuario);
    }
}
