import vista.PagoView;

public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            PagoView ventana = new PagoView();
            ventana.setVisible(true);
        });
    }
}