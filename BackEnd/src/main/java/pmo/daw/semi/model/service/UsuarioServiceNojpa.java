package pmo.daw.semi.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import pmo.daw.semi.model.entities.Usuario;
import pmo.daw.semi.model.repository.UsuarioRepositoryNojpa;

@Service
public class UsuarioServiceNojpa {

    private final UsuarioRepositoryNojpa usuarioRepository;

    public UsuarioServiceNojpa(UsuarioRepositoryNojpa usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario buscar(int id) {
        return usuarioRepository.findById(id);
    }

    public void guardar(Usuario usuario) {
        usuarioRepository.save(usuario);
    }
}
