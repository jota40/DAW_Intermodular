package pmo.daw.semi.model.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import pmo.daw.semi.model.entities.Usuario;
/*
 * No se usa esta solo para comparar
 */
public class UsuarioRepositoryJavaJdbc implements IUsuarioRepository<Usuario> {

	private final JdbcTemplate jdbcTemplate;

	public UsuarioRepositoryJavaJdbc() {
		// Configuración del DataSource H2
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName("org.h2.Driver");
		ds.setUrl("jdbc:h2:mem:jdbcdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE");
		ds.setUsername("sa");
		ds.setPassword("");

		this.jdbcTemplate = new JdbcTemplate(ds);
	}

	// Mapear ResultSet → Usuario
	private Usuario mapRow(ResultSet rs, int rowNum) throws SQLException {
		return new Usuario(rs.getInt("id"), rs.getString("nombre"), rs.getString("email"));
	}

	// Insertar un usuario
	@Override
	public int save(Usuario u) {
		String sql = "INSERT INTO usuarios (nombre, email) VALUES (?, ?)";
		return jdbcTemplate.update(sql, u.getNombre(), u.getEmail());
	}

	// Obtener un usuario por ID
	@Override
	public Usuario findById(int id) {
		String sql = "SELECT * FROM usuarios WHERE id=?";
		return jdbcTemplate.queryForObject(sql, this::mapRow, id);
	}

	// Obtener todos los usuarios
	@Override
	public List<Usuario> findAll() {
		String sql = "SELECT * FROM usuarios";
		return jdbcTemplate.query(sql, this::mapRow);
	}

	// Actualizar un usuario
	@Override
	public void update(Usuario u) {
		String sql = "UPDATE usuarios SET nombre=?, email=? WHERE id=?";
		jdbcTemplate.update(sql, u.getNombre(), u.getEmail(), u.getId());
	}

	// Eliminar un usuario
	@Override
	public void deleteById(int id) {
		String sql = "DELETE FROM usuarios WHERE id=?";
		jdbcTemplate.update(sql, id);
	}
}
