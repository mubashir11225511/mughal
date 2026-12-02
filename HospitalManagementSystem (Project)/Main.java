import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HospitalSystem app = new HospitalSystem();
            app.setVisible(true);
        });
    }
}
