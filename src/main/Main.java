package main;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ZadanieRepository repo = new ZadanieDB();
            View view = new View();
            new Controller(repo, view);
            view.setVisible(true);
        });
    }
}
