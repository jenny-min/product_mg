package dao;

import model.Product;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    //Thêm sản phẩm
    public void addProduct(Product product) {
        String sql = "INSERT INTO product(name, price, quantity) VALUES (?, ?, ?)";
        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.setInt(3, product.getQuantity());

            ps.executeUpdate();

            //Lấy id từ DB
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int generatedId = rs.getInt(1);
                product.setId(generatedId);
            }

            System.out.println("Thêm thành công: " + product);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //Lấy dữ liệu
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM product";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                )
        {while(rs.next()){
                Product p = new Product();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
                p.setQuantity(rs.getInt("quantity"));

                products.add(p);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return products;
    }

    //Cập nhật
    public void updateProduct(Product product) {
        String sql = "UPDATE product SET name=?, price=?, quantity=? WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ) {
            ps.setString(1,product.getName());
            ps.setDouble(2, product.getPrice());
            ps.setInt(3, product.getQuantity());
            ps.setInt(4, product.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Cập nhật sản phẩm thành công!");
            } else {
                System.out.println("Không tìm thấy sản phẩm có id " + product.getId());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    //Xóa sản phẩm
    public void deleteProduct(int id) {
        String sql = "DELETE FROM product WHERE id=?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ) {
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Xóa thành công sản phẩm có ID: " + id);
            } else {
                System.out.println("Không tìm thấy sản phẩm có ID " + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
