package com.escom.ui;

import javax.swing.*;

public class MainForm extends JFrame {

    public MainForm() {
        super("Gestión de Categorías y Eventos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Categorías", new CategoriaPanel());
        tabs.addTab("Eventos", new EventoPanel());

        add(tabs);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainForm().setVisible(true));
    }
}
