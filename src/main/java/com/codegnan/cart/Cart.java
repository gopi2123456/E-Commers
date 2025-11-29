package com.codegnan.cart;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import com.codegnan.cartitem.CartItemDTO;

public class Cart {
	private int user_id;
	
	

	    public Cart(int user_id) {
		super();
		this.user_id = user_id;
	}
	    

		public int getUser_id() {
			return user_id;
		}

		public void setUser_id(int user_id) {
			this.user_id = user_id;
		}


		// preserves insertion order
	    private final Map<Integer, CartItemDTO> items = new LinkedHashMap<>();

	    public Cart() { }

	    /** Return map of items (key = productId). Useful for DAO implementation. */
	    public Map<Integer, CartItemDTO> getItems() {
	        return items;
	    }

	    /** Return all items as a collection. */
	    public Collection<CartItemDTO> getItemList() {
	        return items.values();
	    }

	    /** Add item to cart. If already present, increases quantity. */
	    public void addItem(CartItemDTO item) {
	        if (item == null) return;
	        int pid = item.getProductId();
	        CartItemDTO existing = items.get(pid);
	        if (existing == null) {
	            // clone a small DTO to avoid external mutation (optional)
	            CartItemDTO copy = new CartItemDTO(pid, item.getName(), item.getPrice(),
	                                               item.getQuantity(), item.getImagePath());
	            items.put(pid, copy);
	        } else {
	            existing.setQuantity(existing.getQuantity() + item.getQuantity());
	        }
	    }

	    /** Update quantity for a product. If qty <= 0 the item is removed. */
	    public void updateQuantity(int productId, int quantity) {
	        if (!items.containsKey(productId)) return;
	        if (quantity <= 0) {
	            items.remove(productId);
	        } else {
	            items.get(productId).setQuantity(quantity);
	        }
	    }

	    /** Remove an item by productId. */
	    public void removeItem(int productId) {
	        items.remove(productId);
	    }

	    /** Clear the whole cart. */
	    public void clear() {
	        items.clear();
	    }

	    /** Total number of distinct products in the cart. */
	    public int getDistinctItemCount() {
	        return items.size();
	    }

	    /** Total quantity (sum of quantities). */
	    public int getTotalQuantity() {
	        return items.values().stream().mapToInt(CartItemDTO::getQuantity).sum();
	    }

	    /** Total amount: sum of (price * quantity) using BigDecimal. */
	    public BigDecimal getTotalAmount() {
	        BigDecimal total = BigDecimal.ZERO;
	        for (CartItemDTO it : items.values()) {
	            BigDecimal price = it.getPrice() != null ? it.getPrice() : BigDecimal.ZERO;
	            BigDecimal subtotal = price.multiply(BigDecimal.valueOf(it.getQuantity()));
	            total = total.add(subtotal);
	        }
	        return total;
	    }

	    /** true if no items */
	    public boolean isEmpty() {
	        return items.isEmpty();
	    }
	}


