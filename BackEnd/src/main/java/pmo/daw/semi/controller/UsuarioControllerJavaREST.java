package pmo.daw.semi.controller;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import pmo.daw.semi.model.entities.Usuario;
import pmo.daw.semi.model.service.UsuarioServiceJava;
/*
 * Al estar desconectado de spring necesita arrancar su propio servidor web
 */
public class UsuarioControllerJavaREST {

	private static UsuarioServiceJava usuarioServiceJava = new UsuarioServiceJava();

	public static void start() throws IOException {
		HttpServer server = HttpServer.create(new InetSocketAddress(8088), 0);

		server.createContext("/usuarios", new UsuariosHandler());

		server.setExecutor(null); // crea un executor por defecto
		server.start();
		System.out.println("Servidor iniciado en http://localhost:8088");
	}

	static class UsuariosHandler implements HttpHandler {
		@Override
		public void handle(HttpExchange exchange) throws IOException {
			String method = exchange.getRequestMethod();
			String path = exchange.getRequestURI().getPath();
			String response = "";

			// GET /usuarios -> listar todos
			if (method.equals("GET") && path.equals("/usuarios")) {
				response = findAll();

				// POST /usuarios -> crear usuario
			} else if (method.equals("POST") && path.equals("/usuarios")) {
				InputStream is = exchange.getRequestBody();
				String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
				response = save(body);

				// GET /usuarios/{id} -> obtener por id
			} else if (method.equals("GET") && path.matches("/usuarios/\\d+")) {
				int id = Integer.parseInt(path.substring("/usuarios/".length()));
				Usuario u = usuarioServiceJava.findById(id);
				response = (u != null) ? u.toString() : "Usuario no encontrado";

				// PUT /usuarios/{id} -> actualizar
			} else if (method.equals("PUT") && path.matches("/usuarios/\\d+")) {
				int id = Integer.parseInt(path.substring("/usuarios/".length()));
				InputStream is = exchange.getRequestBody();
				String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
				String[] partes = body.split(",");
				if (partes.length == 2) {
					usuarioServiceJava.update(id, partes[0].trim(), partes[1].trim());
					response = "Usuario actualizado";
				} else {
					response = "Formato inválido, usar nombre,email";
				}

				// DELETE /usuarios/{id} -> eliminar
			} else if (method.equals("DELETE") && path.matches("/usuarios/\\d+")) {
				int id = Integer.parseInt(path.substring("/usuarios/".length()));
				usuarioServiceJava.delete(id);
				response = "Usuario eliminado";

			} else {
				response = "Ruta o método no soportado";
			}

			exchange.sendResponseHeaders(200, response.getBytes().length);
			OutputStream os = exchange.getResponseBody();
			os.write(response.getBytes());
			os.close();
		}

		private String save(String body) {
			// espera formato simple: nombre,email
			String[] partes = body.split(",");
			if (partes.length == 2) {
				usuarioServiceJava.crearUsuario(partes[0].trim(), partes[1].trim());
				return "Usuario creado";
			} else {
				return "Formato inválido, usar nombre,email";
			}
		}

		private String findAll() {
			List<Usuario> usuarios = usuarioServiceJava.findAll();
			StringBuilder sb = new StringBuilder();
			for (Usuario u : usuarios)
				sb.append(u).append("\n");
			return sb.toString();
		}
	}
}
