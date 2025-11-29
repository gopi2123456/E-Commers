package com.codegnan.productservice;

import java.util.List;

import com.codegnan.productdto.ProductListDto;

public interface ProductListService {
	List<ProductListDto> getAllProducts();

    
    List<ProductListDto> searchProducts(String keyword);

    
    ProductListDto getProductById(int id);

    
    int createProduct(ProductListDto product) throws ServiceException;

   
    int updateProduct(ProductListDto product) throws ServiceException;

    
    int deleteProduct(int id) throws ServiceException;
}
