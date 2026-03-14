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

    public List<Usuario> findAll() {
        return usuarioRepositoryJPA.findAll();
    }

    public Usuario findById(Integer id) {
        return usuarioRepositoryJPA.findById(id).orElse(null);
    }

    public Usuario save(Usuario usuario) {
        return usuarioRepositoryJPA.save(usuario);
   }
    
    public void deleteById(Integer id) {
        usuarioRepositoryJPA.deleteById(id);
    }

}
