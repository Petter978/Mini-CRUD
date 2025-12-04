package model;

import connection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ProductDAO {
    private final DBConnection connect = new DBConnection();

    public List<Product> list() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products";

        try (Connection con = connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product p = new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity")
                );
                list.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error listing: " + e);
        }
        return list;
    }

    public boolean register(Product p) {
        String sql = "INSERT INTO products (name, price, quantity) VALUES (?,?,?)";
        try (Connection con = connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.name());
            ps.setDouble(2, p.price());
            ps.setInt(3, p.quantity());
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "SQL Error: " + e);
            return false;
        }
    }

    public boolean modify(Product p) {
        String sql = "UPDATE products SET name=?, price=?, quantity=? WHERE id=?";
        try (Connection con = connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.name());
            ps.setDouble(2, p.price());
            ps.setInt(3, p.quantity());
            ps.setInt(4, p.id());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println("SQL Error: " + e);
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM products WHERE id=?";
        try (Connection con = connect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println("SQL Error: " + e);
            return false;
        }
    }
}