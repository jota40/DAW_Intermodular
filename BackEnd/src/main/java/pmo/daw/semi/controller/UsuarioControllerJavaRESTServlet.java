package pmo.daw.semi.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serial;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import pmo.daw.semi.model.entities.Usuario;
import pmo.daw.semi.model.service.UsuarioServiceJava;

@WebServlet("/usuarios-servlet/*") // Endpoint en Tomcat embebido de Spring Boot
public class UsuarioControllerJavaRESTServlet extends HttpServlet {

    @Serial
    private static final long serialVersionUID = 1L;
    private UsuarioServiceJava usuarioServiceJava = new UsuarioServiceJava();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getPathInfo(); // Ejemplo: /123 o null

        resp.setContentType(MediaType.TEXT_PLAIN_VALUE);
        PrintWriter out = resp.getWriter();

        if (path == null || path.equals("/")) {
            // GET /usuarios-java -> listar todos
            List<Usuario> usuarios = usuarioServiceJava.listarUsuarios();
            for (Usuario u : usuarios) {
                out.println(u);
            }
        } else {
            // GET /usuarios-java/{id} -> obtener por id
            try {
                int id = Integer.parseInt(path.substring(1)); // eliminar /
                Usuario u = usuarioServiceJava.buscarUsuario(id);
                if (u != null) {
                    out.println(u);
                } else {
                    out.println("Usuario no encontrado");
                }
            } catch (NumberFormatException e) {
                out.println("ID inválido");
            }
        }

        out.close();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String body = req.getReader().lines().collect(Collectors.joining());
        String[] partes = body.split(",");
        resp.setContentType(MediaType.TEXT_PLAIN_VALUE);
        PrintWriter out = resp.getWriter();

        if (partes.length == 2) {
            usuarioServiceJava.crearUsuario(partes[0].trim(), partes[1].trim());
            out.println("Usuario creado");
        } else {
            out.println("Formato inválido, usar nombre,email");
        }
        out.close();
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getPathInfo();
        resp.setContentType(MediaType.TEXT_PLAIN_VALUE);
        PrintWriter out = resp.getWriter();

        if (path != null && path.matches("/\\d+")) {
            int id = Integer.parseInt(path.substring(1));
            String body = req.getReader().lines().collect(Collectors.joining());
            String[] partes = body.split(",");
            if (partes.length == 2) {
                usuarioServiceJava.actualizarUsuario(id, partes[0].trim(), partes[1].trim());
                out.println("Usuario actualizado");
            } else {
                out.println("Formato inválido, usar nombre,email");
            }
        } else {
            out.println("ID inválido");
        }

        out.close();
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getPathInfo();
        resp.setContentType(MediaType.TEXT_PLAIN_VALUE);
        PrintWriter out = resp.getWriter();

        if (path != null && path.matches("/\\d+")) {
            int id = Integer.parseInt(path.substring(1));
            usuarioServiceJava.eliminarUsuario(id);
            out.println("Usuario eliminado");
        } else {
            out.println("ID inválido");
        }

        out.close();
    }
}
