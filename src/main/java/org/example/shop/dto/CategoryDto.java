package org.example.shop.dto;


import org.example.shop.model.Category;

public class CategoryDto {
    public String name;
    public String description;
    public String image;

    public Category toCategory() {
        Category category = new Category();
        category.setName(this.name);
        category.setDescription(this.description);
        category.setImage(this.image);

        return category;
    }
}
