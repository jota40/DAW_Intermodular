package pmo.daw.semi.model.repository;

import java.util.List;

public interface IUsuarioRepository<T> {

	// Insertar un usuario
	int save(T u);

	// Obtener un usuario por ID
	T findById(int id);

	// Obtener todos los usuarios
	List<T> findAll();

	// Actualizar un usuario
	void update(T u);

	// Eliminar un usuario
	void deleteById(int id);

}