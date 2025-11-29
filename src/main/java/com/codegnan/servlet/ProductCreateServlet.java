package com.codegnan.servlet;

import java.io.IOException;
import java.math.BigDecimal;

import com.codegnan.productdao.ProductListDaoImpl;
import com.codegnan.productdto.ProductListDto;
import com.codegnan.productservice.ProductListService;
import com.codegnan.productservice.ProductListServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/product/create")
public class ProductCreateServlet extends HttpServlet {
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
            throw new ServletException("Failed to initialize ProductCreateServlet", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/ProductAdd.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            ProductListDto dto = new ProductListDto();
            dto.setName(req.getParameter("name"));
            dto.setDescription(req.getParameter("description"));
            dto.setPrice(new BigDecimal(req.getParameter("price")));
            dto.setStock(Integer.parseInt(req.getParameter("stock")));
            // ...set other fields as needed

            int created = service.createProduct(dto);// safe: service was initialized
            if (created > 0) {
                resp.sendRedirect(req.getContextPath() + "/products");
            } else {
                req.setAttribute("error", "Product not created");
                req.getRequestDispatcher("/WEB-INF/ProductAdd.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
