package com.codegnan.productdto;

import java.math.BigDecimal;

public class ProductListDto {
	private int id;
    private String name;
    private String description;
    private BigDecimal price;
    private int stock;
    private String imagePath;
	public ProductListDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ProductListDto(int id, String name, String description, BigDecimal price, int stock, String imagePath) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.stock = stock;
		this.imagePath = imagePath;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public String getImagePath() {
		return imagePath;
	}
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	@Override
	public String toString() {
		return "ProductListDto [id=" + id + ", name=" + name + ", description=" + description + ", price=" + price
				+ ", stock=" + stock + ", imagePath=" + imagePath + "]";
	}
    
}
