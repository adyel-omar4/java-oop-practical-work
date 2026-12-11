package app;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class ActivitePratiqueApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Le thème système n'est pas obligatoire ; Swing utilise son thème par défaut.
            }
            new Dashboard().setVisible(true);
        });
    }
}
