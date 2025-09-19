package dao;

import config.ConexionDB;
import models.Producto;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public void createTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS productos (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "codigoBarras VARCHAR(50) UNIQUE NOT NULL, " +
                "nombre VARCHAR(100) NOT NULL, " +
                "precio DECIMAL(10,2) NOT NULL, " +
                "inventario INT NOT NULL)";

        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement()) {
            st.execute(sql);
        }
    }

    public Producto insertProduct(Producto p) throws SQLException {
        String sql = "INSERT INTO productos (codigoBarras, nombre, precio, inventario) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getCodigoBarras());
            ps.setString(2, p.getNombre());
            ps.setBigDecimal(3, p.getPrecio());
            ps.setInt(4, p.getInventario());
            int affected = ps.executeUpdate();
            if (affected == 0) throw new SQLException("Insert failed, no rows affected.");

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    p.setId(rs.getInt(1));
                }
            }
        }
        return p;
    }

    public List<Producto> getAllProducts() throws SQLException {
        List<Producto> list = new ArrayList<>();
        String sql = "SELECT id, codigoBarras, nombre, precio, inventario FROM productos";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            System.out.println("=== Lista de productos ===");
            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("codigoBarras"),
                        rs.getString("nombre"),
                        rs.getBigDecimal("precio"),
                        rs.getInt("inventario")
                );
                list.add(p);
            }
        }
        return list;
    }

    public boolean updatePriceAndInventoryById(int id, BigDecimal newPrice, int newInventory) throws SQLException {
        String sql = "UPDATE productos SET precio = ?, inventario = ? WHERE id = ?";

        try (Connection conn = ConexionDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, newPrice);
            ps.setInt(2, newInventory);
            ps.setInt(3, id);
            int affected = ps.executeUpdate();
            return affected > 0;
        }
    }

    public boolean deleteProductById(int id) throws SQLException {
        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int affected = ps.executeUpdate();
            return affected > 0;
        }
    }

    public void deleteAllProducts() throws SQLException {
        try (Connection conn = ConexionDB.getConnection();
             Statement st = conn.createStatement()) {
            st.executeUpdate("DELETE FROM productos");
        }
    }

    public static void insertarProductos() {
        String sql = "INSERT INTO productos (codigoBarras, nombre, precio, inventario) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Producto 1
            pstmt.setString(1, "1234567890123");
            pstmt.setString(2, "Laptop Lenovo");
            pstmt.setBigDecimal(3, new java.math.BigDecimal("15000.50"));
            pstmt.setInt(4, 10);
            pstmt.executeUpdate();

            // Producto 2
            pstmt.setString(1, "9876543210987");
            pstmt.setString(2, "Mouse Logitech");
            pstmt.setBigDecimal(3, new java.math.BigDecimal("599.99"));
            pstmt.setInt(4, 50);
            pstmt.executeUpdate();

            // Producto 3
            pstmt.setString(1, "5556667778889");
            pstmt.setString(2, "Teclado Mecánico");
            pstmt.setBigDecimal(3, new java.math.BigDecimal("1200.00"));
            pstmt.setInt(4, 20);
            pstmt.executeUpdate();

            System.out.println("Productos insertados correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al insertar productos: " + e.getMessage());
        }
    }

    public static void leerTodosLosProductos() {
        String sql = "SELECT id, codigoBarras, nombre, precio, inventario FROM productos";

        try (Connection conn = ConexionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("=== Lista de productos ===");

            while (rs.next()) {
                int id = rs.getInt("id");
                String codigoBarras = rs.getString("codigoBarras");
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                int inventario = rs.getInt("inventario");


                System.out.printf("%d | %s | %s | %.2f | %d%n",
                        id, codigoBarras, nombre, precio, inventario);
            }

        } catch (SQLException e) {
            System.out.println("Error al leer los productos: " + e.getMessage());
        }
    }

    public static void actualizarPrecioEInventario(int idProducto, double nuevoPrecio, int nuevoInventario) {
        String sql = "UPDATE productos SET precio = ?, inventario = ? WHERE id = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, nuevoPrecio);
            pstmt.setInt(2, nuevoInventario);
            pstmt.setInt(3, idProducto);

            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0) {
                System.out.println("Producto actualizado correctamente.");
            } else {
                System.out.println("No se encontró un producto con ID " + idProducto);
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar el producto: " + e.getMessage());
        }
    }

    public static void eliminarProductoPorId(int idProducto) {
        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idProducto);

            int filasEliminadas = pstmt.executeUpdate();

            if (filasEliminadas > 0) {
                System.out.println("Producto eliminado correctamente.");
            } else {
                System.out.println("No se encontró un producto con ID " + idProducto);
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar el producto: " + e.getMessage());
        }
    }

    public static void buscarProductoPorCodigo(String codigoBarras) {
        String sql = "SELECT id, codigoBarras, nombre, precio, inventario FROM productos WHERE codigoBarras = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, codigoBarras);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String codigo = rs.getString("codigoBarras");
                    String nombre = rs.getString("nombre");
                    double precio = rs.getDouble("precio");
                    int inventario = rs.getInt("inventario");

                    System.out.printf("%d | %s | %s | %.2f | %d%n",
                            id, codigo, nombre, precio, inventario);
                } else {
                    System.out.println("No se encontró un producto con código de barras: " + codigoBarras);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar el producto: " + e.getMessage());
        }
    }

    public static void buscarProductoPorNombre(String nombreParte) {
        String sql = "SELECT id, codigoBarras, nombre, precio, inventario FROM productos WHERE nombre LIKE ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + nombreParte + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                boolean encontrado = false;
                while (rs.next()) {
                    encontrado = true;
                    int id = rs.getInt("id");
                    String codigo = rs.getString("codigoBarras");
                    String nombre = rs.getString("nombre");
                    double precio = rs.getDouble("precio");
                    int inventario = rs.getInt("inventario");

                    System.out.printf("ID: %d | Código: %s | Nombre: %s | Precio: %.2f | Inventario: %d%n",
                            id, codigo, nombre, precio, inventario);
                }
                if (!encontrado) {
                    System.out.println("No se encontraron productos con nombre que contenga: " + nombreParte);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar productos por nombre: " + e.getMessage());
        }
    }

    public static void buscarProductosPorInventario(int cantidadMaxima) {
        String sql = "SELECT id, codigoBarras, nombre, precio, inventario FROM productos WHERE inventario <= ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, cantidadMaxima);

            try (ResultSet rs = pstmt.executeQuery()) {
                boolean encontrado = false;
                while (rs.next()) {
                    encontrado = true;
                    int id = rs.getInt("id");
                    String codigo = rs.getString("codigoBarras");
                    String nombre = rs.getString("nombre");
                    double precio = rs.getDouble("precio");
                    int inventario = rs.getInt("inventario");

                    System.out.printf(" %d | %s | %s | %.2f | %d%n",
                            id, codigo, nombre, precio, inventario);
                }
                if (!encontrado) {
                    System.out.println("No se encontraron productos con inventario menor o igual a " + cantidadMaxima);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar productos por inventario: " + e.getMessage());
        }
    }

    public static boolean existeProductoPorCodigo(String codigoBarras) {
        String sql = "SELECT 1 FROM productos WHERE codigoBarras = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, codigoBarras);

            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next(); // true si hay al menos un registro
            }

        } catch (SQLException e) {
            System.out.println("Error al verificar existencia del producto: " + e.getMessage());
            return false;
        }
    }

}
