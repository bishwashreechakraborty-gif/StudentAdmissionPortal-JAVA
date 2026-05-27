import ui.MainFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Use system look-and-feel for a native feel on Windows/macOS
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
