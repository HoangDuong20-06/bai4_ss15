package org.game.bai4_ss15;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public String applyDiscount(String categoryName, double discountPercentage) {

        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new RuntimeException("Phần trăm giảm giá không hợp lệ");
        }

        int updatedRows = productRepository.updatePriceByCategory(categoryName, discountPercentage);

        if (updatedRows == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm nào để cập nhật");
        }

        return "Cập nhật thành công " + updatedRows + " sản phẩm";
    }
}
