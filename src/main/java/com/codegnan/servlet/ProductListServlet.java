package com.codegnan.servlet;
import java.io.IOException;
import java.util.List;
import com.codegnan.productdao.ProductListDao;
import com.codegnan.productdao.ProductListDaoImpl;
import com.codegnan.productdto.ProductListDto;
import com.codegnan.productservice.ProductListService;
import com.codegnan.productservice.ProductListServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductListServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final System.Logger logger = System.getLogger(ProductListServlet.class.getName());

    private ProductListService productService;

    @Override
    public void init() throws ServletException {
        super.init();
        // Initialize DAO -> Service. Replace with DI or context lookup if you prefer.
        ProductListDao dao = new ProductListDaoImpl(); // change package/name if needed
        this.productService = new ProductListServiceImpl(dao);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Ensure UTF-8 for request and response
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String q = req.getParameter("q");
        try {
            List<ProductListDto> products;
            if (q != null && !q.trim().isEmpty()) {
                String cleaned = q.trim();
                products = productService.searchProducts(cleaned);
                req.setAttribute("searchQuery", cleaned);
            } else {
                products = productService.getAllProducts();
            }

            req.setAttribute("products", products);
            // forward to JSP
            req.getRequestDispatcher("/product_list.jsp").forward(req, resp);

        } catch (Exception e) {
            logger.log(System.Logger.Level.ERROR, "Unexpected error in ProductListServlet", e);
            req.setAttribute("error", "Unexpected error. Please contact admin.");
            req.getRequestDispatcher("/product_list.jsp").forward(req, resp);
        }
    }

    // Optional: support POST by delegating to GET (useful if a search form uses POST)
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
			doGet(req, resp);
		} catch (ServletException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}