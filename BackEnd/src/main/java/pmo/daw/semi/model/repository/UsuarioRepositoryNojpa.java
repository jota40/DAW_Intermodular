package pmo.daw.semi.model.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import pmo.daw.semi.model.entities.Usuario;

@Repository
public class UsuarioRepositoryNojpa implements IUsuarioRepository<Usuario> {

	private final JdbcTemplate jdbcTemplate;

	public UsuarioRepositoryNojpa(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
/*		new RowMapper<T>() {
			@Override
			public T mapRow(ResultSet rs, int rowNum) throws SQLException {
				// TODO Auto-generated method stub
				return null;
			}
		};
*/

	// Mapear manualmente ResultSet → Usuario
	private Usuario mapRow(ResultSet rs, int rowNum) throws SQLException {
		return new Usuario(rs.getInt("id"), rs.getString("nombre"), rs.getString("email"));
	}

	@Override
	public List<Usuario> findAll() {
		String sql = "SELECT * FROM usuarios";
		return jdbcTemplate.query(sql, this::mapRow);
	}

	@Override
	public Usuario findById(int id) {
		String sql = "SELECT * FROM usuarios WHERE id=?";
		return jdbcTemplate.queryForObject(sql, this::mapRow, id);
	}

	@Override
	public int save(Usuario usuario) {
		String sql = "INSERT INTO usuarios (nombre, email) VALUES (?, ?)";
		return jdbcTemplate.update(sql, usuario.getNombre(),
				usuario.getEmail());
	}

	@Override
	public void update(Usuario u) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteById(int id) {
		// TODO Auto-generated method stub
		
	}
}
