package validator;

import model.Product;

public class ProductValidator {
    public static void validate(Product product) {
        if (product.getName() == null || product.getName().isEmpty()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống!");
        }

        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Giá sản phẩm phải > 0");
        }

        if (product.getQuantity() < 0) {
            throw new IllegalArgumentException("Số lượng sản phẩm không được âm");
        }
    }

    public static void validateId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID không hợp lệ");
        }
    }
}
