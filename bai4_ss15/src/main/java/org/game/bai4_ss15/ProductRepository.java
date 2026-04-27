package org.game.bai4_ss15;

import jakarta.transaction.Transactional;
import org.game.bai4_ss15.modal.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p
        SET p.price = p.price - (p.price * :discount / 100)
        WHERE p.category = :category
        AND p.status = 'ACTIVE'
    """)
    int updatePriceByCategory(
            @Param("category") String category,
            @Param("discount") double discount
    );
}
