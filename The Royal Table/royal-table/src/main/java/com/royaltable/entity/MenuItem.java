package com.royaltable.entity;

import jakarta.persistence.*;

@Entity
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // VEG / NONVEG
    private String category;

    // STARTER / MAIN / DESSERT
    private String subCategory;

    private Double price;

    // ------------------------------
    // DEFAULT CONSTRUCTOR (Required)
    // ------------------------------
    public MenuItem() {}

    // -----------------------------------------------------------
    // PARAMETERIZED CONSTRUCTOR (Used in CommandLineRunner)
    // -----------------------------------------------------------
    public MenuItem(Long id, String name, String category, String subCategory, Double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.subCategory = subCategory;
        this.price = price;
    }

    // ------------------------------
    // GETTERS & SETTERS
    // ------------------------------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getSubCategory() { return subCategory; }
    public void setSubCategory(String subCategory) { this.subCategory = subCategory; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
