package com.dual.aad;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class App extends JFrame {

    private DatabaseManager db = new DatabaseManager();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtUser, txtPass;
    private JButton btnLogin;

    // Main UI
    private JPanel mainPanel;
    private JPanel loginPanel;

    public App() {
        setTitle("Gestión de Inventario (CRUD Java + MySQL)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                db.close();
            }
        });
        setSize(500, 300);
        setLocationRelativeTo(null);

        initLoginUI();
    }

    private void initLoginUI() {
        loginPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        loginPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        loginPanel.add(new JLabel("Usuario:"));
        txtUser = new JTextField();
        loginPanel.add(txtUser);

        loginPanel.add(new JLabel("Contraseña:"));
        txtPass = new JPasswordField(); // JPasswordField para seguridad
        loginPanel.add(txtPass);

        btnLogin = new JButton("Iniciar Sesión");
        btnLogin.addActionListener(e -> attemptLogin());
        loginPanel.add(btnLogin);

        getContentPane().add(loginPanel);
    }

    private void attemptLogin() {
        String u = txtUser.getText();
        String p = txtPass.getText();

        if (db.login(u, p)) {
            JOptionPane.showMessageDialog(this, "Bienvenido " + u);
            getContentPane().remove(loginPanel);
            initMainUI();
            revalidate();
            repaint();
            setSize(800, 600); // Resize for CRUD
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initMainUI() {
        mainPanel = new JPanel(new BorderLayout());

        // Toolbar
        JToolBar toolbar = new JToolBar();
        JButton btnAdd = new JButton("Agregar");
        JButton btnUpd = new JButton("Actualizar Seleccionado");
        JButton btnDel = new JButton("Eliminar Seleccionado");
        JButton btnRef = new JButton("Refrescar Lista");

        btnAdd.addActionListener(e -> showProductDialog(null));
        btnUpd.addActionListener(e -> editProduct());
        btnDel.addActionListener(e -> deleteProduct());
        btnRef.addActionListener(e -> loadData());

        toolbar.add(btnAdd);
        toolbar.add(btnUpd);
        toolbar.add(btnDel);
        toolbar.add(btnRef);
        mainPanel.add(toolbar, BorderLayout.NORTH);

        // Table
        String[] columnNames = { "ID", "Nombre", "Descripción", "Precio", "Stock" };
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        getContentPane().add(mainPanel);
        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Producto> data = db.leerProductos();
        for (Producto p : data) {
            Object[] row = {
                    p.getId(),
                    p.getNombre(),
                    p.getDescripcion(),
                    p.getPrecio(),
                    p.getStock()
            };
            tableModel.addRow(row);
        }
    }

    private void editProduct() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto");
            return;
        }

        // Cargar datos actuales
        Object[] currentData = new Object[5];
        for (int i = 0; i < 5; i++)
            currentData[i] = tableModel.getValueAt(row, i);

        showProductDialog(currentData);
    }

    private void deleteProduct() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto");
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar este producto?", "Confirmar",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (db.eliminarProducto(id)) {
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar");
            }
        }
    }

    private void showProductDialog(Object[] existingData) {
        JDialog dialog = new JDialog(this, "Producto", true);
        dialog.setLayout(new GridLayout(5, 2));
        dialog.setSize(300, 200);

        JTextField txtName = new JTextField();
        JTextField txtDesc = new JTextField();
        JTextField txtPrice = new JTextField();
        JTextField txtStock = new JTextField();

        if (existingData != null) {
            txtName.setText((String) existingData[1]);
            txtDesc.setText((String) existingData[2]);
            txtPrice.setText(existingData[3].toString());
            txtStock.setText(existingData[4].toString());
        }

        dialog.add(new JLabel("Nombre:"));
        dialog.add(txtName);
        dialog.add(new JLabel("Descripción:"));
        dialog.add(txtDesc);
        dialog.add(new JLabel("Precio:"));
        dialog.add(txtPrice);
        dialog.add(new JLabel("Stock:"));
        dialog.add(txtStock);

        JButton save = new JButton("Guardar");
        save.addActionListener(ev -> {
            try {
                String n = txtName.getText();
                String d = txtDesc.getText();
                double p = Double.parseDouble(txtPrice.getText());
                int s = Integer.parseInt(txtStock.getText());

                if (existingData == null) {
                    if (db.crearProducto(n, d, p, s)) {
                        loadData();
                        dialog.dispose();
                    } else {
                        JOptionPane.showMessageDialog(dialog, "Error al crear");
                    }
                } else {
                    int id = (int) existingData[0];
                    if (db.actualizarProducto(id, n, d, p, s)) {
                        loadData();
                        dialog.dispose();
                    } else {
                        JOptionPane.showMessageDialog(dialog, "Error al actualizar");
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Precio y Stock deben ser números validos");
            }
        });

        dialog.add(new JLabel(""));
        dialog.add(save);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}
