package com.codegnan.productdao;

import java.util.List;

import com.codegnan.productdto.ProductListDto;
import com.codegnan.productservice.ServiceException;

public interface ProductListDao {
	List<ProductListDto> findAll();

    List<ProductListDto> search(String keyword);

    ProductListDto findById(int id);

    int create(ProductListDto product);

    int update(ProductListDto product);

    int delete(int id) throws ServiceException;
}
