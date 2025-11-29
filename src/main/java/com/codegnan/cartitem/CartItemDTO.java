package com.codegnan.cartitem;

import java.math.BigDecimal;

public class CartItemDTO {
	private int productId;
    private String name;
    private BigDecimal price;
    private int quantity;
    private String imagePath;
	public CartItemDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CartItemDTO(int productId, String name, BigDecimal price, int quantity, String imagePath) {
		super();
		this.productId = productId;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		this.imagePath = imagePath;
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getImagePath() {
		return imagePath;
	}
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	@Override
	public String toString() {
		return "CartItemDTO [productId=" + productId + ", name=" + name + ", price=" + price + ", quantity=" + quantity
				+ ", imagePath=" + imagePath + "]";
	}
    
    

}
