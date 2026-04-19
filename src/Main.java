import controlador.Controlador;
import vista.VentanaPrincipal;

public class Main {
    public static void main(String[] args) {
        VentanaPrincipal vista = new VentanaPrincipal();
        new Controlador(vista);
        vista.setVisible(true);
    }
}