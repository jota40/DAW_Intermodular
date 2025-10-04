package pmo.daw.semi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pmo.daw.semi.model.entities.Usuario;
import pmo.daw.semi.model.service.UsuarioServiceJpa;

@RestController
@RequestMapping("/api/jpa/usuarios")
public class UsuarioControllerJpa {

    private final UsuarioServiceJpa usuarioServiceJPA;

    public UsuarioControllerJpa(UsuarioServiceJpa usuarioServiceJPA) {
        this.usuarioServiceJPA = usuarioServiceJPA;
    }

    @GetMapping
    public List<Usuario> getUsuarios() {
        return usuarioServiceJPA.listar();
    }

    @GetMapping("/{id}")
    public Usuario getUsuario(@PathVariable Integer id) {
        return usuarioServiceJPA.buscar(id);
    }

    @PostMapping
    public Usuario createUsuario(@RequestBody Usuario usuario) {
        return usuarioServiceJPA.guardar(usuario);
    }
}
