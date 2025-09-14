package me.iamkhs.springelasticsearch.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@Getter
@Setter
@Document(indexName = "products")
public class Product {
    @Id
    private String id;

    @Field(type = FieldType.Text) // make it analyzed
    private String title;

    @Field(type = FieldType.Text) // make it analyzed
    private String description;
    private Double price;
    private String category;
    private boolean inStock;

    public Product(String title, String description, Double price, String category, boolean inStock) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.category = category;
        this.inStock = inStock;
    }
}