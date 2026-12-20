package main;

import javax.swing.SwingUtilities;
import ui.UniversityPortalGUI;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new UniversityPortalGUI();
        });
    }
}
