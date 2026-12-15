package main;

import javax.swing.SwingUtilities;
import ui.StaffManagementGUI;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StaffManagementGUI gui = new StaffManagementGUI();
            gui.setVisible(true);
        });
    }
}
