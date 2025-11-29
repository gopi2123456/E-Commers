package com.codegnan.servlet;

import java.io.IOException;

import com.codegnan.productdao.ProductListDaoImpl;
import com.codegnan.productdto.ProductListDto;
import com.codegnan.productservice.ProductListService;
import com.codegnan.productservice.ProductListServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product/edit")
public class ProductEditServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ProductListService service;

    @Override
    public void init() throws ServletException {
        super.init();
        try {
            // instantiate the DAO and pass it into the service
            ProductListDaoImpl dao = new ProductListDaoImpl();
            this.service = new ProductListServiceImpl(dao);
        } catch (Exception e) {
            // fail fast if initialization fails
            throw new ServletException("Failed to initialize ProductEditServlet", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        ProductListDto dto = service.getProductById(id);

        req.setAttribute("product", dto);
        req.getRequestDispatcher("product-edit.jsp").forward(req, resp);
    }
}
