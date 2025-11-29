package com.codegnan.cartitemdao;

import com.codegnan.cart.Cart;
import com.codegnan.cartitem.CartItemDTO;

public interface CartDAO {
	
	public void addToCart(Cart cart, CartItemDTO item);

    public void updateQuantity(Cart cart, int productId, int quantity);

    public void removeItem(Cart cart, int productId);

    public void clearCart(Cart cart);
	

}
