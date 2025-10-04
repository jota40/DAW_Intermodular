package pmo.daw.semi.view;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import pmo.daw.semi.presenter.UsuarioPresenterJava;

public class UsuarioViewJavaPresenter extends JFrame implements IUsuarioViewJavaPresenter {
    private JTextField txtId = new JTextField(5);
    private JTextField txtNombre = new JTextField(20);
    private JTextField txtEmail = new JTextField(20);
    private JTextArea areaUsuarios = new JTextArea(10, 40);
    private JButton btnCrear = new JButton("Crear");
    private JButton btnListar = new JButton("Listar");
    private JButton btnActualizar = new JButton("Actualizar");
    private JButton btnEliminar = new JButton("Eliminar");

    private UsuarioPresenterJava usuarioPresenterJava;

    public UsuarioViewJavaPresenter() {
        setTitle("CRUD Usuarios - MVP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelForm = new JPanel();
        panelForm.add(new JLabel("ID:")); panelForm.add(txtId);
        panelForm.add(new JLabel("Nombre:")); panelForm.add(txtNombre);
        panelForm.add(new JLabel("Email:")); panelForm.add(txtEmail);

        JPanel panelButtons = new JPanel();
        panelButtons.add(btnCrear);
        panelButtons.add(btnListar);
        panelButtons.add(btnActualizar);
        panelButtons.add(btnEliminar);

        add(panelForm, BorderLayout.NORTH);
        add(panelButtons, BorderLayout.CENTER);
        add(new JScrollPane(areaUsuarios), BorderLayout.SOUTH);

        // Eventos delegados al presenter
        btnCrear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { usuarioPresenterJava.crearUsuario(); }
        });
        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { usuarioPresenterJava.listarUsuarios(); }
        });
        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { usuarioPresenterJava.actualizarUsuario(); }
        });
        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { usuarioPresenterJava.eliminarUsuario(); }
        });

        pack();
        setVisible(true);
    }

    // Métodos de la interfaz UsuarioView
    public String getNombre() { return txtNombre.getText(); }
    public String getEmail() { return txtEmail.getText(); }
    public String getId() { return txtId.getText(); }

    public void mostrarUsuarios(String usuarios) {
        areaUsuarios.setText(usuarios);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void setPresenter(UsuarioPresenterJava usuarioPresenterJava) {
        this.usuarioPresenterJava = usuarioPresenterJava;
    }
}
