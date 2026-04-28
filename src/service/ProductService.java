package service;

import dao.ProductDAO;
import model.Product;
import validator.ProductValidator;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
    private ProductDAO productDAO = new ProductDAO();

    //Thêm sản phẩm
    public void  addProduct(String name, double price, int quantity){
        Product p = new Product(name, price, quantity);

        try {
            ProductValidator.validate(p);
            productDAO.addProduct(p);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //Lấy danh sách
    public List<Product> getAllProducts(){
        return productDAO.getAllProducts();
    }

    //Cập nhật sản phẩm
    public void updateProduct(int id, String name, double price, int quantity){
        Product p = new Product(name, price, quantity);
        p.setId(id);

        try {
            ProductValidator.validate(p);
            productDAO.updateProduct(p);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //Xóa sản phẩm
    public void deleteProduct(int id){
        try {
            ProductValidator.validateId(id);
            productDAO.deleteProduct(id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
