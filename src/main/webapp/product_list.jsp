<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.List, java.math.BigDecimal, com.codegnan.productdto.ProductListDto" %>

<%!
    // Class-level declaration so JSP compiles (placed outside _jspService)
    private String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>

<%
    // Read attributes placed by ProductListServlet
    String searchQuery = (String) request.getAttribute("searchQuery");
    List<ProductListDto> products = (List<ProductListDto>) request.getAttribute("products");
%>

<jsp:include page="header.jsp"/>
<jsp:include page="message.jsp"/>

<div class="container" style="margin-top:28px; max-width:1200px;">

    <h2 class="section-title" style="margin-bottom:18px;">
        <%= (searchQuery != null && !searchQuery.trim().isEmpty())
                ? "Search results for \"" + escapeHtml(searchQuery) + "\""
                : "All Products" %>
    </h2>

    <%
        if (products == null || products.isEmpty()) {
    %>
        <div class="msg-info" style="padding:18px; text-align:center; max-width:800px; margin:24px auto;">
            No products found. <a href="<%= request.getContextPath() %>/products">View all products</a>
        </div>
    <%
        } else {
    %>

    <style>
        /* small local styles for product grid (you can move to layout.css) */
        .product-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
            gap: 18px;
            align-items: start;
        }
        .product-card {
            background: #fff;
            border-radius: 10px;
            box-shadow: 0 6px 18px rgba(0,0,0,0.06);
            padding: 12px;
            text-align: center;
            display:flex;
            flex-direction:column;
            justify-content:space-between;
            min-height: 320px;
        }
        .product-card img {
            max-width:100%;
            height:150px;
            object-fit:cover;
            border-radius:8px;
        }
        .product-title {
            font-size:16px;
            font-weight:600;
            margin:10px 0 6px 0;
            color:#111827;
        }
        .product-price {
            color:#0f172a;
            font-weight:700;
            margin-bottom:6px;
        }
        .product-meta { color:#6b7280; font-size:13px; margin-bottom:8px; }
        .card-actions {
            margin-top:10px;
            display:flex;
            gap:8px;
            justify-content:center;
            align-items:center;
        }
        .btn-primary {
            background:#3d57ff;
            color:white;
            border:none;
            padding:8px 12px;
            border-radius:8px;
            cursor:pointer;
            text-decoration:none;
            font-weight:600;
        }
        .btn-outline {
            background:white;
            border:1px solid #d1d5db;
            padding:8px 12px;
            border-radius:8px;
            cursor:pointer;
        }
        .out-of-stock {
            color:#ef4444;
            font-weight:600;
        }
        @media (max-width:600px) {
            .product-card { min-height: 280px; }
            .product-card img { height:130px; }
        }
    </style>

    <div class="product-grid">
        <%
            for (ProductListDto p : products) {
                int id = p.getId();
                String name = p.getName() != null ? p.getName() : "";
                BigDecimal price = p.getPrice() != null ? p.getPrice() : BigDecimal.ZERO;
                int stock = p.getStock();
                String img = p.getImagePath();
                String imgSrc = (img == null || img.trim().isEmpty())
                                ? request.getContextPath() + "/assets/no-image.png"
                                : request.getContextPath() + "/uploads/" + escapeHtml(img);
        %>

        <div class="product-card" role="region" aria-labelledby="prod-<%= id %>-title">
            <div>
                <a href="<%= request.getContextPath() %>/product?id=<%= id %>" style="text-decoration:none; color:inherit;">
                    <img src="<%= imgSrc %>" alt="<%= escapeHtml(name) %>">
                    <div id="prod-<%= id %>-title" class="product-title"><%= escapeHtml(name) %></div>
                </a>

                <div class="product-price">₹<%= price.toPlainString() %></div>

                <div class="product-meta">
                    <% if (stock > 0) { %>
                        In stock: <strong><%= stock %></strong>
                    <% } else { %>
                        <span class="out-of-stock">Out of stock</span>
                    <% } %>
                </div>
            </div>

            <div class="card-actions">
                <a class="btn-outline" href="<%= request.getContextPath() %>/product?id=<%= id %>">View</a>

                <%
                    if (stock > 0) {
                %>
                    <form action="<%= request.getContextPath() %>/cart" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="productId" value="<%= id %>">
                        <input type="hidden" name="qty" value="1">
                        <button type="submit" class="btn-primary">Add to Cart</button>
                    </form>
                <%
                    } else {
                %>
                    <button class="btn-outline" disabled>Unavailable</button>
                <%
                    }
                %>
            </div>
        </div>

        <%
            } // end for
        %>
    </div> <!-- .product-grid -->

    <%
        } // end else products exist
    %>

</div> <!-- .container -->

<jsp:include page="footer.jsp"/>
