package com.dual.aad;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {

    private Connection conn;
    private static final String URL = "jdbc:mysql://localhost:3310/gestion_inventario";
    private static final String USER = "root"; // Cambiar según configuración local
    private static final String PASSWORD = "root"; // Cambiar según configuración local

    public DatabaseManager() {
        // Cargar Driver (a veces es necesario en versiones antiguas)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // d) Se ha establecido la conexión.
    public boolean connect() {
        try {
            if (conn != null && !conn.isClosed()) {
                return true;
            }
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión establecida con MySQL.");
            return true;
        } catch (SQLException e) {
            System.err.println("Error al conectar: " + e.getMessage());
            return false;
        }
    }

    // i) Se han eliminado los objetos una vez finalizada su función.
    public void close() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Login function
    public boolean login(String username, String password) {
        if (!connect())
            return false;

        String query = "SELECT * FROM usuarios WHERE username = ? AND password = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                // g) Se han definido los objetos destinados a almacenar el resultado de las
                // consultas.
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // f) Se han desarrollado aplicaciones que modifican el contenido de la base de
    // datos.
    public boolean crearProducto(String nombre, String descripcion, double precio, int stock) {
        if (!connect())
            return false;

        String sql = "INSERT INTO productos (nombre, descripcion, precio, stock) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, descripcion);
            pstmt.setDouble(3, precio);
            pstmt.setInt(4, stock);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // h) Se han desarrollado aplicaciones que efectúan consultas.
    public List<Producto> leerProductos() {
        List<Producto> productos = new ArrayList<>();
        if (!connect())
            return productos;

        String sql = "SELECT * FROM productos";
        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio"),
                        rs.getInt("stock"));
                productos.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productos;
    }

    public boolean actualizarProducto(int id, String nombre, String descripcion, double precio, int stock) {
        if (!connect())
            return false;

        String sql = "UPDATE productos SET nombre=?, descripcion=?, precio=?, stock=? WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, descripcion);
            pstmt.setDouble(3, precio);
            pstmt.setInt(4, stock);
            pstmt.setInt(5, id);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarProducto(int id) {
        if (!connect())
            return false;

        String sql = "DELETE FROM productos WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // j) Se han gestionado las transacciones.
    public void transaccionSimulada() {
        if (!connect())
            return;

        try {
            System.out.println("Iniciando transacción...");
            conn.setAutoCommit(false); // Inicio de transacción explícita

            // Operación 1: Insertar producto de prueba
            String sql1 = "INSERT INTO productos (nombre, descripcion, precio, stock) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps1 = conn.prepareStatement(sql1)) {
                ps1.setString(1, "Producto Test Transacción");
                ps1.setString(2, "Test commit/rollback");
                ps1.setDouble(3, 10.0);
                ps1.setInt(4, 100);
                ps1.executeUpdate();
                System.out.println("Insertado producto temporal.");
            }

            // Simulación de validación o error
            // Si todo está bien:
            conn.commit();
            System.out.println("Transacción confirmada (COMMIT).");

            // Si hubiera error:
            // conn.rollback();
            // System.out.println("Transacción deshecha (ROLLBACK).");

        } catch (SQLException e) {
            try {
                if (conn != null)
                    conn.rollback();
                System.out.println("Error detectado. Rollback ejecutado.");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (conn != null)
                    conn.setAutoCommit(true); // Restaurar autocommit
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
