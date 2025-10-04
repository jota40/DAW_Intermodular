package pmo.daw.semi.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pmo.daw.semi.model.entities.Usuario;

public interface UsuarioRepositoryJpa extends JpaRepository<Usuario, Integer> {
}
