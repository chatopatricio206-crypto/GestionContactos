package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public JTextField txtNombre, txtTelefono, txtEmail;
    public JButton btnAgregar, btnExportar;
    public JTable tabla;
    public DefaultTableModel modeloTabla;
    public JProgressBar barra;

    public VentanaPrincipal() {
        setTitle("Gestión de Contactos");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane pestañas = new JTabbedPane();

        // PANEL CONTACTOS
        JPanel panelContactos = new JPanel(new BorderLayout());

        JPanel panelFormulario = new JPanel(new GridLayout(4,2));
        panelFormulario.add(new JLabel("Nombre"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Teléfono"));
        txtTelefono = new JTextField();
        panelFormulario.add(txtTelefono);

        panelFormulario.add(new JLabel("Email"));
        txtEmail = new JTextField();
        panelFormulario.add(txtEmail);

        btnAgregar = new JButton("Agregar");
        btnExportar = new JButton("Exportar");

        panelFormulario.add(btnAgregar);
        panelFormulario.add(btnExportar);

        panelContactos.add(panelFormulario, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(new String[]{"Nombre","Teléfono","Email"},0);
        tabla = new JTable(modeloTabla);

        panelContactos.add(new JScrollPane(tabla), BorderLayout.CENTER);

        barra = new JProgressBar();
        panelContactos.add(barra, BorderLayout.SOUTH);

        // PANEL ESTADÍSTICAS
        JPanel panelEstadisticas = new JPanel();
        panelEstadisticas.add(new JLabel("Estadísticas aquí"));

        pestañas.add("Contactos", panelContactos);
        pestañas.add("Estadísticas", panelEstadisticas);

        add(pestañas);
    }
}