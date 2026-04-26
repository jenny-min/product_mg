package service;

import dao.ProductDAO;
import model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
    private ProductDAO productDAO = new ProductDAO();

    //Thêm sản phẩm
    public void  addProduct(String name, double price, int quantity){
        Product p = new Product(name, price, quantity);
        productDAO.addProduct(p);
    }

    //Lấy danh sách
    public List<Product> getAllProducts(){
        return productDAO.getAllProducts();
    }

    //Cập nhật sản phẩm
    public void updateProduct(int id, String name, double price, int quantity){
        Product p = new Product(name, price, quantity);
        p.setId(id);
        productDAO.updateProduct(p);
    }
}
