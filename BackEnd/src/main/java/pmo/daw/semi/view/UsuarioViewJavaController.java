package pmo.daw.semi.view;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class UsuarioViewJavaController extends JFrame {

	public JTextField txtNombre = new JTextField(20);
	public JTextField txtEmail = new JTextField(20);
	public JTextField txtId = new JTextField(5);
    public JButton btnCrear = new JButton("Crear");
    public JButton btnListar = new JButton("Listar");
    public JButton btnActualizar = new JButton("Actualizar");
    public JButton btnEliminar = new JButton("Eliminar");
    public JTextArea areaUsuarios = new JTextArea(10, 40);

    public UsuarioViewJavaController() {
        setTitle("CRUD Usuarios MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelForm = new JPanel();
        panelForm.add(new JLabel("ID:"));
        panelForm.add(txtId);
        panelForm.add(new JLabel("Nombre:"));
        panelForm.add(txtNombre);
        panelForm.add(new JLabel("Email:"));
        panelForm.add(txtEmail);

        JPanel panelButtons = new JPanel();
        panelButtons.add(btnCrear);
        panelButtons.add(btnListar);
        panelButtons.add(btnActualizar);
        panelButtons.add(btnEliminar);

        add(panelForm, BorderLayout.NORTH);
        add(panelButtons, BorderLayout.CENTER);
        add(new JScrollPane(areaUsuarios), BorderLayout.SOUTH);

        pack();
        setVisible(true);
    }
}
