package ec.ups.edu.icc.repaso01.models;

import java.math.BigDecimal;

public class ProductModel {
    private Long id;
    private String name;
    private String category;
    private BigDecimal price;
    private Integer stock;
    private String active;
    public ProductModel() {
    }
    public ProductModel(Long id, String name, String category, BigDecimal price, Integer stock, String active) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.active = active;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    public Integer getStock() {
        return stock;
    }
    public void setStock(Integer stock) {
        this.stock = stock;
    }
    public String getActive() {
        return active;
    }
    public void setActive(String active) {
        this.active = active;
    }

    
}
