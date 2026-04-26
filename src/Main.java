import model.Product;
import service.ProductService;

import java.util.List;
import java.util.Scanner;

public class Main {
    static ProductService ps = new ProductService();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        do {
            System.out.println("MENU");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Cập nhật sản phẩm");

            System.out.println("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Nhập tên sản phẩm: ");
                    String name = sc.nextLine();
                    System.out.println("Nhập giá sản phẩm: ");
                    double price = Double.parseDouble(sc.nextLine());
                    System.out.println("Nhập số lượng sản phẩm: ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    ps.addProduct(name,price,quantity);
                    break;

                case 2:
                    List<Product> products = ps.getAllProducts();
                    for (Product p : products) {
                        System.out.println(p);
                    }
                    break;
                case 3:
                    System.out.println("Nhập id sản phẩm cần cập nhật: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhập tên mới: ");
                    String newName = sc.nextLine();
                    System.out.println("Nhập gia mới: ");
                    double newPrice = Double.parseDouble(sc.nextLine());
                    System.out.println("Nhập số lượng mới: ");
                    int newQuantity = Integer.parseInt(sc.nextLine());

                    ps.updateProduct(id,newName,newPrice,newQuantity);
            }

        } while (true);
    }
}