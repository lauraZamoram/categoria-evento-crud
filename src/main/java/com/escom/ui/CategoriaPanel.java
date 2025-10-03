package com.escom.ui;

import com.escom.dao.CategoriaDAO;
import com.escom.model.Categoria;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CategoriaPanel extends JPanel {
    private final CategoriaDAO dao = new CategoriaDAO();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Nombre", "Descripción"}, 0);
    private final JTable table = new JTable(model);

    private final JTextField tfId = new JTextField(5);
    private final JTextField tfNombre = new JTextField(15);
    private final JTextField tfDesc = new JTextField(20);

    public CategoriaPanel() {
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new FlowLayout());
        form.add(new JLabel("ID:")); form.add(tfId);
        form.add(new JLabel("Nombre:")); form.add(tfNombre);
        form.add(new JLabel("Descripción:")); form.add(tfDesc);

        JButton btnAdd = new JButton("Agregar");
        JButton btnUpdate = new JButton("Actualizar");
        JButton btnDelete = new JButton("Eliminar");
        JButton btnRefresh = new JButton("Refrescar");

        form.add(btnAdd); form.add(btnUpdate); form.add(btnDelete); form.add(btnRefresh);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnRefresh.addActionListener(e -> loadAll());
        btnAdd.addActionListener(e -> insert());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> delete());

        loadAll();
    }

    private void loadAll() {
        try {
            List<Categoria> list = dao.getAll();
            model.setRowCount(0);
            for (Categoria c : list)
                model.addRow(new Object[]{c.getId(), c.getNombre(), c.getDescripcion()});
        } catch (Exception e) { showError(e); }
    }

    private void insert() {
        try {
            Categoria c = new Categoria(null, tfNombre.getText(), tfDesc.getText(), null);
            dao.insert(c);
            loadAll();
        } catch (Exception e) { showError(e); }
    }

    private void update() {
        try {
            Categoria c = new Categoria(Integer.parseInt(tfId.getText()), tfNombre.getText(), tfDesc.getText(), null);
            dao.update(c);
            loadAll();
        } catch (Exception e) { showError(e); }
    }

    private void delete() {
        try {
            dao.delete(Integer.parseInt(tfId.getText()));
            loadAll();
        } catch (Exception e) { showError(e); }
    }

    private void showError(Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
