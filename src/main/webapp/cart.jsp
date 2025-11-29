<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.Collection, com.codegnan.cart.Cart, com.codegnan.cartitem.CartItemDTO, java.math.BigDecimal" %>

<jsp:include page="header.jsp"/>
<jsp:include page="message.jsp"/>

<%
    // Get cart from session
    Cart cart = (Cart) session.getAttribute("cart");
    if (cart == null) {
        // show empty cart immediately
%>
<div class="container" style="margin-top:28px; max-width:1000px;">
    <h2>Your Cart</h2>
    <div class="msg-info">Your cart is empty. <a href="<%=request.getContextPath()%>/products">Continue shopping</a>.</div>
</div>

<jsp:include page="footer.jsp"/>
<%
        return;
    }

    Collection<CartItemDTO> items = cart.getItemList(); // adjust if your method name differs
%>

<div class="container" style="margin-top:28px; max-width:1000px;">
    <h2>Your Cart</h2>

    <% if (items == null || items.isEmpty()) { %>
        <div class="msg-info">Your cart is empty. <a href="<%=request.getContextPath()%>/products">Continue shopping</a>.</div>
    <% } else { %>

        <form action="<%= request.getContextPath() %>/cart" method="post">
            <input type="hidden" name="action" value="update"/>
            <table class="cart-table" style="width:100%; border-collapse:collapse;">
                <thead>
                    <tr style="text-align:left; border-bottom:1px solid #ddd;">
                        <th style="padding:10px;">Product</th>
                        <th style="padding:10px; width:140px;">Price</th>
                        <th style="padding:10px; width:120px;">Quantity</th>
                        <th style="padding:10px; width:140px;">Subtotal</th>
                        <th style="padding:10px; width:120px;">Action</th>
                    </tr>
                </thead>
                <tbody>
                <% for (CartItemDTO it : items) {
                        int pid = it.getProductId();
                        String name = it.getName() != null ? it.getName() : "";
                        BigDecimal price = it.getPrice() != null ? it.getPrice() : BigDecimal.ZERO;
                        int qty = it.getQuantity();
                        BigDecimal subtotal = price.multiply(new BigDecimal(qty));
                %>
                    <tr style="border-bottom:1px solid #f0f0f0;">
                        <td style="padding:10px; vertical-align:middle;">
                            <div style="display:flex; gap:10px; align-items:center;">
                                <% if (it.getImagePath() != null && !it.getImagePath().trim().isEmpty()) { %>
                                    <img src="<%= request.getContextPath() %>/uploads/<%= it.getImagePath() %>" alt="<%= name %>" style="height:56px; object-fit:cover; border-radius:6px;">
                                <% } else { %>
                                    <img src="<%= request.getContextPath() %>/assets/no-image.png" alt="no image" style="height:56px; object-fit:cover; border-radius:6px;">
                                <% } %>
                                <div>
                                    <div style="font-weight:600;"><%= name %></div>
                                </div>
                            </div>
                        </td>

                        <td style="padding:10px; vertical-align:middle;">₹<%= price.toPlainString() %></td>

                        <td style="padding:10px; vertical-align:middle;">
                            <!-- Single-item update form -->
                            <form action="<%= request.getContextPath() %>/cart" method="post" style="display:flex; gap:8px; align-items:center;">
                                <input type="hidden" name="action" value="update"/>
                                <input type="hidden" name="productId" value="<%= pid %>"/>
                                <input type="number" name="quantity" value="<%= qty %>" min="0" style="width:72px; padding:6px; border:1px solid #ccc; border-radius:4px;">
                                <button type="submit" style="padding:6px 10px; border-radius:6px; border:none; background:#3d57ff; color:white; cursor:pointer;">Update</button>
                            </form>
                        </td>

                        <td style="padding:10px; vertical-align:middle;">₹<%= subtotal.toPlainString() %></td>

                        <td style="padding:10px; vertical-align:middle;">
                            <form action="<%= request.getContextPath() %>/cart" method="post" style="display:inline;">
                                <input type="hidden" name="action" value="remove"/>
                                <input type="hidden" name="productId" value="<%= pid %>"/>
                                <button type="submit" style="padding:6px 10px; border-radius:6px; border:1px solid #e53e3e; background:white; color:#e53e3e; cursor:pointer;">Remove</button>
                            </form>
                        </td>
                    </tr>
                <% } %>
                </tbody>
            </table>
        </form>

        <div style="display:flex; justify-content:space-between; align-items:center; margin-top:18px;">
            <div>
                <a href="<%= request.getContextPath() %>/products" style="text-decoration:none; color:#3d57ff;">&larr; Continue shopping</a>
            </div>

            <div style="text-align:right; min-width:300px;">
                <div style="font-size:16px; margin-bottom:8px;">
                    Total items: <strong><%= cart.getTotalQuantity() %></strong>
                </div>
                <div style="font-size:20px; font-weight:700;">
                    Total amount: ₹<%= cart.getTotalAmount().toPlainString() %>
                </div>
                <div style="margin-top:12px; display:flex; gap:8px; justify-content:flex-end;">
                    <form action="<%= request.getContextPath() %>/cart" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="clear"/>
                        <button type="submit" style="padding:8px 12px; border-radius:6px; border:1px solid #777; background:white; cursor:pointer;">Clear Cart</button>
                    </form>

                    <a href="<%= request.getContextPath() %>/checkout" style="padding:8px 14px; border-radius:6px; background:#16a34a; color:white; text-decoration:none;">Proceed to Checkout</a>
                </div>
            </div>
        </div>

    <% } %>
</div>

<jsp:include page="footer.jsp"/>
