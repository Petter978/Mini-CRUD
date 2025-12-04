package app;
import com.formdev.flatlaf.FlatDarkLaf; // Modern Look and Feel
import controller.WindowController;
import gui.MainWindow;
import model.ProductDAO;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("Could not load FlatLaf, using default design.");
        }

        ProductDAO dao = new ProductDAO();
        MainWindow view = new MainWindow();
        
        WindowController ctrl = new WindowController(dao, view);
        ctrl.start();
    }
}