package com.codegnan.productdao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.productdto.ProductListDto;
import com.codegnan.util.DBUtil;

public class ProductListDaoImpl implements ProductListDao {

    // -----------------------------------------
    // Convert ResultSet row → DTO
    // -----------------------------------------
    private ProductListDto mapRow(ResultSet rs) throws SQLException {
        return new ProductListDto(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getBigDecimal("price"),
                rs.getInt("stock"),
                rs.getString("image_path")
        );
    }

    // -----------------------------------------
    // 1. Find all products
    // -----------------------------------------
    @Override
    public List<ProductListDto> findAll() {
        List<ProductListDto> list = new ArrayList<>();

        String sql = "SELECT id, name, description, price, stock, image_path " +
                     "FROM products ORDER BY id DESC";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // -----------------------------------------
    // 2. Search products
    // -----------------------------------------
    @Override
    public List<ProductListDto> search(String keyword) {
        List<ProductListDto> list = new ArrayList<>();

        String sql = "SELECT id, name, description, price, stock, image_path " +
                     "FROM products " +
                     "WHERE LOWER(name) LIKE ? OR LOWER(description) LIKE ? " +
                     "ORDER BY id DESC";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String pattern = "%" + keyword.toLowerCase() + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // -----------------------------------------
    // 3. Find by ID
    // -----------------------------------------
    @Override
    public ProductListDto findById(int id) {
        ProductListDto product = null;

        String sql = "SELECT id, name, description, price, stock, image_path " +
                     "FROM products WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    product = mapRow(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return product;
    }

    // -----------------------------------------
    // 4. Create new product
    // -----------------------------------------
    @Override
    public int create(ProductListDto p) {
        String sql = "INSERT INTO products(name, description, price, stock, image_path) " +
                     "VALUES (?,?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getDescription());
            ps.setBigDecimal(3, p.getPrice());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getImagePath());

            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // -----------------------------------------
    // 5. Update product
    // -----------------------------------------
    @Override
    public int update(ProductListDto p) {
        String sql = "UPDATE products SET name=?, description=?, price=?, stock=?, image_path=? " +
                     "WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getDescription());
            ps.setBigDecimal(3, p.getPrice());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getImagePath());
            ps.setInt(6, p.getId());

            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // -----------------------------------------
    // 6. Delete product
    // -----------------------------------------
    @Override
    public int delete(int id) {
        String sql = "DELETE FROM products WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

	
	
}
