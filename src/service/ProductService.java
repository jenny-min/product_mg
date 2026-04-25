package service;

import dao.ProductDAO;
import model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
    private ProductDAO productDAO = new ProductDAO();

    public void  addProduct(String name, double price, int quantity){
        Product p = new Product(name, price, quantity);
        productDAO.addProduct(p);
    }

    public List<Product> getAllProducts(){
        return productDAO.getAllProducts();
    }
}
