package pmo.daw.semi.model.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import pmo.daw.semi.model.entities.Usuario;

public class UsuarioRepositoryJava implements IUsuarioRepository<Usuario> {

	private Connection getConnection() throws SQLException {
		return DriverManager.getConnection("jdbc:h2:mem:jdbcdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE", "sa", "");
	}

	@Override
	public int save(Usuario usuario) {
		String sql = "INSERT INTO usuarios (nombre, email) VALUES (?, ?)";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, usuario.getNombre());
			ps.setString(2, usuario.getEmail());
			return ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return -1;
	}

	@Override
	public Usuario findById(int id) {
		String sql = "SELECT * FROM usuarios WHERE id=?";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new Usuario(rs.getInt("id"), rs.getString("nombre"), rs.getString("email"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Usuario> findAll() {
		List<Usuario> lista = new ArrayList<>();
		String sql = "SELECT * FROM usuarios";
		try (Connection con = getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				lista.add(new Usuario(rs.getInt("id"), rs.getString("nombre"), rs.getString("email")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lista;
	}

	@Override
	public void update(Usuario usuario) {
		String sql = "UPDATE usuarios SET nombre=?, email=? WHERE id=?";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, usuario.getNombre());
			ps.setString(2, usuario.getEmail());
			ps.setInt(3, usuario.getId());
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteById(int id) {
		String sql = "DELETE FROM usuarios WHERE id=?";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
