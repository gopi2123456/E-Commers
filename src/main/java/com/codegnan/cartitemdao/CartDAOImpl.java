package com.codegnan.cartitemdao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.codegnan.cart.Cart;
import com.codegnan.cartitem.CartItemDTO;
import com.codegnan.util.DBUtil;

public class CartDAOImpl implements CartDAO {

    @Override
    public void addToCart(Cart cart, CartItemDTO item) {
        try {
            int userId = cart.getUser_id();

            // SQL: insert new or update quantity
            String sql = 
                "INSERT INTO cart_items(user_id, product_id, quantity) VALUES (?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE quantity = quantity + ?";

            try (Connection con = DBUtil.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, userId);
                ps.setInt(2, item.getProductId());
                ps.setInt(3, item.getQuantity());
                ps.setInt(4, item.getQuantity());   // increase quantity

                ps.executeUpdate();
            }

            // Update in-memory cart
            cart.addItem(item);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateQuantity(Cart cart, int productId, int quantity) {
        try {
            int userId = cart.getUser_id();

            String sql = "UPDATE cart_items SET quantity = ? WHERE user_id = ? AND product_id = ?";

            try (Connection con = DBUtil.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, quantity);
                ps.setInt(2, userId);
                ps.setInt(3, productId);

                ps.executeUpdate();
            }

            // Update in-memory
            cart.updateQuantity(productId, quantity);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void removeItem(Cart cart, int productId) {
        try {
            int userId = cart.getUser_id();

            String sql = "DELETE FROM cart_items WHERE user_id = ? AND product_id = ?";

            try (Connection con = DBUtil.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, userId);
                ps.setInt(2, productId);

                ps.executeUpdate();
            }

            // update in-memory
            cart.removeItem(productId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void clearCart(Cart cart) {
        try {
            int userId = cart.getUser_id();

            String sql = "DELETE FROM cart_items WHERE user_id = ?";

            try (Connection con = DBUtil.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, userId);
                ps.executeUpdate();
            }

            // Clear in-memory
            cart.clear();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
