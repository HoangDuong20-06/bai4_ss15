package org.game.bai4_ss15.controller;

import org.game.bai4_ss15.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/discount")
    public String discount(
            @RequestParam String categoryName,
            @RequestParam double discountPercentage
    ) {
        return productService.applyDiscount(categoryName, discountPercentage);
    }
}
