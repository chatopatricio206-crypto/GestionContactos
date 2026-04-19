package controlador;

import modelo.Contacto;
import vista.VentanaPrincipal;

import javax.swing.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.util.ArrayList;

public class Controlador {

    private VentanaPrincipal vista;
    private ArrayList<Contacto> lista = new ArrayList<>();

    public Controlador(VentanaPrincipal vista) {
        this.vista = vista;

        vista.btnAgregar.addActionListener(e -> agregar());
        vista.btnExportar.addActionListener(e -> exportar());

        // Evento teclado (Enter agrega)
        vista.txtNombre.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK_ENTER){
                    agregar();
                }
            }
        });

        // Evento mouse (clic derecho)
        vista.tabla.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if(SwingUtilities.isRightMouseButton(e)){
                    JOptionPane.showMessageDialog(null, "Click derecho detectado");
                }
            }
        });
    }

    private void agregar() {
        String n = vista.txtNombre.getText();
        String t = vista.txtTelefono.getText();
        String e = vista.txtEmail.getText();

        Contacto c = new Contacto(n,t,e);
        lista.add(c);

        vista.modeloTabla.addRow(new Object[]{n,t,e});
    }

    private void exportar() {
        try {
            vista.barra.setValue(0);

            FileWriter writer = new FileWriter("contactos.csv");

            for(int i=0;i<lista.size();i++){
                Contacto c = lista.get(i);
                writer.write(c.getNombre()+","+c.getTelefono()+","+c.getEmail()+"\n");
                vista.barra.setValue((i+1)*100/lista.size());
            }

            writer.close();
            JOptionPane.showMessageDialog(null,"Exportado correctamente");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}