package com.escom.ui;

import com.escom.dao.CategoriaDAO;
import com.escom.dao.EventoDAO;
import com.escom.model.Categoria;
import com.escom.model.Evento;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class EventoPanel extends JPanel {
    private final EventoDAO dao = new EventoDAO();
    private final CategoriaDAO catDao = new CategoriaDAO();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Nombre", "Descripción", "Fecha", "Categoría"}, 0);
    private final JTable table = new JTable(model);

    private final JTextField tfId = new JTextField(5);
    private final JTextField tfNombre = new JTextField(15);
    private final JTextField tfDesc = new JTextField(20);
    private final JTextField tfFecha = new JTextField(10); // yyyy-MM-dd
    private final JComboBox<Categoria> cbCategoria = new JComboBox<>();

    public EventoPanel() {
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new FlowLayout());
        form.add(new JLabel("ID:")); form.add(tfId);
        form.add(new JLabel("Nombre:")); form.add(tfNombre);
        form.add(new JLabel("Descripción:")); form.add(tfDesc);
        form.add(new JLabel("Fecha (yyyy-MM-dd):")); form.add(tfFecha);
        form.add(new JLabel("Categoría:")); form.add(cbCategoria);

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

        loadCategorias();
        loadAll();
    }

    private void loadCategorias() {
        try {
            cbCategoria.removeAllItems();
            List<Categoria> list = catDao.getAll();
            for (Categoria c : list) cbCategoria.addItem(c);
        } catch (Exception e) { showError(e); }
    }

    private void loadAll() {
        try {
            List<Evento> list = dao.getAll();
            model.setRowCount(0);
            for (Evento e : list)
                model.addRow(new Object[]{e.getId(), e.getNombre(), e.getDescripcion(), e.getFecha(), e.getCategoriaNombre()});
        } catch (Exception e) { showError(e); }
    }

    private void insert() {
        try {
            Categoria c = (Categoria) cbCategoria.getSelectedItem();
            Evento e = new Evento(null, tfNombre.getText(), tfDesc.getText(), Date.valueOf(tfFecha.getText()), c.getId(), null);
            dao.insert(e);
            loadAll();
        } catch (Exception e) { showError(e); }
    }

    private void update() {
        try {
            Categoria c = (Categoria) cbCategoria.getSelectedItem();
            Evento e = new Evento(Integer.parseInt(tfId.getText()), tfNombre.getText(), tfDesc.getText(), Date.valueOf(tfFecha.getText()), c.getId(), null);
            dao.update(e);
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
