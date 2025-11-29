package com.codegnan.productservice;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import com.codegnan.productdao.ProductListDao;
import com.codegnan.productdto.ProductListDto;

/**
 * Concrete implementation of ProductService.
 * Uses ProductListDAOInterface to perform DB operations.
 *
 * Note: This class is intentionally lightweight and synchronous.
 * You can replace DAO instance from caller (e.g. servlet) for testing.
 */
public class ProductListServiceImpl implements ProductListService {

    private final ProductListDao productDao;

    public ProductListServiceImpl(ProductListDao  productDao) {
        this.productDao = Objects.requireNonNull(productDao, "productDao must not be null");
    }

    @Override
    public List<ProductListDto> getAllProducts() {
        return productDao.findAll();
    }

    @Override
    public List<ProductListDto> searchProducts(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return productDao.findAll();
        }
        // Trim and sanitize input for DAO (DAO uses prepared statements)
        String cleaned = keyword.trim();
        return productDao.search(cleaned);
    }

    @Override
    public ProductListDto getProductById(int id) {
        if (id <= 0) return null;
        return productDao.findById(id);
    }

    @Override
    public int createProduct(ProductListDto product) throws ServiceException {
        validateForCreate(product);
        try {
            return productDao.create(product);
        } catch (Exception e) {
            throw new ServiceException("Failed to create product", e);
        }
    }

    @Override
    public int updateProduct(ProductListDto product) throws ServiceException {
        validateForUpdate(product);
        try {
            return productDao.update(product);
        } catch (Exception e) {
            throw new ServiceException("Failed to update product", e);
        }
    }

    @Override
    public  int deleteProduct(int id) throws ServiceException {
        if (id <= 0) return 0;
        try {
            return productDao.delete(id);
        } catch (Exception e) {
            throw new ServiceException("Failed to delete product", e);
        }
    }

    // -------------------------
    // Validation helpers
    // -------------------------
    private void validateForCreate(ProductListDto p) throws ServiceException {
        if (p == null) throw new ServiceException("Product must not be null");
        if (isNullOrEmpty(p.getName())) throw new ServiceException("Product name is required");
        if (p.getPrice() == null) throw new ServiceException("Product price is required");
        if (p.getPrice().compareTo(BigDecimal.ZERO) < 0) throw new ServiceException("Product price must be >= 0");
        if (p.getStock() < 0) throw new ServiceException("Product stock must be >= 0");
        // optional: normalize fields
        p.setName(p.getName().trim());
        if (p.getDescription() != null) p.setDescription(p.getDescription().trim());
        if (p.getImagePath() != null) p.setImagePath(p.getImagePath().trim());
    }

    private void validateForUpdate(ProductListDto p) throws ServiceException {
        if (p == null) throw new ServiceException("Product must not be null");
        if (p.getId() <= 0) throw new ServiceException("Product id is invalid");
        // Reuse create validations for remaining fields
        validateForCreate(p);
    }

    private boolean isNullOrEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }
}
