package com.codegnan.servlet;

import java.io.IOException;

import com.codegnan.cart.Cart;
import com.codegnan.cartitem.CartItemDTO;
import com.codegnan.cartitemdao.CartDAO;
import com.codegnan.cartitemdao.CartDAOImpl;
import com.codegnan.productdao.ProductListDao;               // product DAO interface
import com.codegnan.productdao.ProductListDaoImpl;           // concrete impl that reads products
import com.codegnan.productdto.ProductListDto;           // your product DTO

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * CartServlet - handles add/update/remove actions and shows cart.
 *
 * Requirements:
 *  - Session must contain "userId" (Integer). If not, user is redirected to login.
 *  - Session stores a Cart object under "cart". If absent, one is created and userId set.
 *  - ProductDAO used to fetch product name/price from DB.
 *  - CartDAOImpl persists cart to DB (user-based cart_items table).
 */
@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private CartDAO cartDao;
    private ProductListDao productDao;

    @Override
    public void init() throws ServletException {
        // instantiate your DAOs (or obtain via factory/DI if you have one)
        this.cartDao = new CartDAOImpl();
        this.productDao = new ProductListDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Show cart page (cart.jsp). It will read Cart object from session.
        req.getRequestDispatcher("/cart.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // ensure UTF-8
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        // If you want guests to add to cart, you must change DAO/table to support session_id.
        if (userId == null) {
            // Redirect to login (or show message)
            session.setAttribute("error", "Please login to use the cart.");
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // Ensure session cart exists
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            cart.setUser_id(userId); // important for DB persistence
            session.setAttribute("cart", cart);
        } else {
            // ensure cart has userId set in case it was created before login
            try { cart.setUser_id(userId); } catch (Exception ignored) {}
        }

        String action = req.getParameter("action");
        if (action == null) action = "add";

        try {
            switch (action) {
                case "add":
                    handleAdd(req, resp, session, userId, cart);
                    break;
                case "update":
                    handleUpdate(req, resp, session, userId, cart);
                    break;
                case "remove":
                    handleRemove(req, resp, session, userId, cart);
                    break;
                default:
                    // unknown action - redirect to cart
                    resp.sendRedirect(req.getContextPath() + "/cart");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            session.setAttribute("error", "Cart operation failed: " + ex.getMessage());
            resp.sendRedirect(req.getContextPath() + "/cart");
        }
    }

    // ---------- handlers ----------

    private void handleAdd(HttpServletRequest req, HttpServletResponse resp, HttpSession session,
                           int userId, Cart cart) throws Exception {

        // parse product id and qty safely
        String pidS = req.getParameter("productId");
        String qtyS = req.getParameter("qty");
        int productId;
        int qty = 1;
        try {
            productId = Integer.parseInt(pidS);
            if (qtyS != null && !qtyS.trim().isEmpty()) qty = Math.max(1, Integer.parseInt(qtyS));
        } catch (NumberFormatException nfe) {
            session.setAttribute("error", "Invalid product or quantity.");
            resp.sendRedirect(req.getContextPath() + "/products");
            return;
        }

        // load product details from DB
        ProductListDto p = productDao.findById(productId);
        if (p == null) {
            session.setAttribute("error", "Product not found.");
            resp.sendRedirect(req.getContextPath() + "/products");
            return;
        }
        if (p.getStock() < qty) {
            session.setAttribute("error", "Not enough stock available.");
            resp.sendRedirect(req.getContextPath() + "/product?id=" + productId);
            return;
        }

        // create CartItemDTO with DB values (do not trust client)
        CartItemDTO item = new CartItemDTO(productId, p.getName(), p.getPrice(), qty, p.getImagePath());

        // persist in DB and update session cart
        cartDao.addToCart(cart, item);

        session.setAttribute("success", "Product added to cart.");
        // PRG pattern - redirect to products or back to product
        String from = req.getParameter("from");
        if (from != null && from.equals("detail")) {
            resp.sendRedirect(req.getContextPath() + "/product?id=" + productId);
        } else {
            resp.sendRedirect(req.getContextPath() + "/products");
        }
    }

    private void handleUpdate(HttpServletRequest req, HttpServletResponse resp, HttpSession session,
                              int userId, Cart cart) throws Exception {

        String pidS = req.getParameter("productId");
        String qtyS = req.getParameter("quantity"); // expect "quantity"
        int productId;
        int quantity;
        try {
            productId = Integer.parseInt(pidS);
            quantity = Integer.parseInt(qtyS);
        } catch (NumberFormatException nfe) {
            session.setAttribute("error", "Invalid product or quantity.");
            resp.sendRedirect(req.getContextPath() + "/cart");
            return;
        }

        // update DB and session
        cartDao.updateQuantity(cart, productId, quantity);

        session.setAttribute("success", "Cart updated.");
        resp.sendRedirect(req.getContextPath() + "/cart");
    }

    private void handleRemove(HttpServletRequest req, HttpServletResponse resp, HttpSession session,
                              int userId, Cart cart) throws Exception {

        String pidS = req.getParameter("productId");
        int productId;
        try {
            productId = Integer.parseInt(pidS);
        } catch (NumberFormatException nfe) {
            session.setAttribute("error", "Invalid product.");
            resp.sendRedirect(req.getContextPath() + "/cart");
            return;
        }

        cartDao.removeItem(cart, productId);
        session.setAttribute("success", "Item removed from cart.");
        resp.sendRedirect(req.getContextPath() + "/cart");
    }
}
