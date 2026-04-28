import model.Product;
import service.ProductService;
import utils.InputHelper;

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
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Thoát");

            System.out.println("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    String name = InputHelper.inputString(sc, "Nhập tên sản phẩm: ");
                    double price = InputHelper.inputDouble(sc, "Nhập giá sản phẩm: ");
                    int quantity = InputHelper.inputInt(sc, "Nhập số lượng sản phẩm: ");

                    ps.addProduct(name,price,quantity);
                    break;

                case 2:
                    List<Product> products = ps.getAllProducts();
                    for (Product p : products) {
                        System.out.println(p);
                    }
                    break;
                case 3:
                    int id = InputHelper.inputInt(sc, "Nhập id sản phẩm cần cập nhật: ");
                    String newName = InputHelper.inputString(sc, "Nhập tên mới: ");
                    double newPrice = InputHelper.inputDouble(sc, "Nhập gia mới: ");
                    int newQuantity = InputHelper.inputInt(sc, "Nhập số lượng mới: ");

                    ps.updateProduct(id,newName,newPrice,newQuantity);
                    break;
                case 4:
                    id = InputHelper.inputInt(sc, "Nhập ID sản phẩm cần xóa: ");
                    ps.deleteProduct(id);
                    break;
                case 5:
                    System.exit(0);
                    break;
                default:
                    System.err.println("Lựa chọn không hợp lệ! Vui lòng chọn lại");
            }

        } while (true);
    }
}