package org.example.shop.dto;

import org.example.shop.model.Product;

public class ProductDto {
    public String title;
    public String description;
    public java.math.BigDecimal price;
    public Integer stock;
    public Long categoryId;

    public Product toProduct() {
        Product product = new Product();
        product.setTitle(this.title);
        product.setDescription(this.description);
        product.setPrice(this.price);
        product.setStock(this.stock);

        return product;
    }

}
