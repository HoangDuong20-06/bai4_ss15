package org.game.bai4_ss15.modal;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String category;

    private Double price;

    private String status;

    public Long getId() { return id; }

    public String getCategory() { return category; }

    public void setCategory(String category) { this.category = category; }

    public Double getPrice() { return price; }

    public void setPrice(Double price) { this.price = price; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}
