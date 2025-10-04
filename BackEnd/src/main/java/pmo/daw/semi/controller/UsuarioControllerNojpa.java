package pmo.daw.semi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pmo.daw.semi.model.entities.Usuario;
import pmo.daw.semi.model.service.UsuarioServiceNojpa;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioControllerNojpa {

    private final UsuarioServiceNojpa usuarioService;

    public UsuarioControllerNojpa(UsuarioServiceNojpa usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<Usuario> getUsuarios() {
        return usuarioService.listar();
    }

    @GetMapping("/{id}")
    public Usuario getUsuario(@PathVariable int id) {
        return usuarioService.buscar(id);
    }

    @PostMapping
    public String createUsuario(@RequestBody Usuario usuario) {
        usuarioService.guardar(usuario);
        return "Usuario guardado correctamente";
    }
}
