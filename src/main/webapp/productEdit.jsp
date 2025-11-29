<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.codegnan.productdto.ProductListDto" %>

<%
    ProductListDto p = (ProductListDto) request.getAttribute("product");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Product</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-4">

    <h2>Edit Product</h2>
    <hr>

    <% if (p == null) { %>
        <p class="text-danger">Product not found.</p>
    <% } else { %>

    <form action="${pageContext.request.contextPath}/product/edit" method="post">

        <!-- Hidden ID -->
        <input type="hidden" name="id" value="<%= p.getId() %>">

        <div class="mb-3">
            <label class="form-label">Product Name</label>
            <input type="text" name="name" class="form-control"
                   value="<%= p.getName() %>" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Description</label>
            <textarea name="description" class="form-control" rows="3"><%= p.getDescription() %></textarea>
        </div>

        <div class="mb-3">
            <label class="form-label">Price</label>
            <input type="number" step="0.01" name="price" class="form-control"
                   value="<%= p.getPrice() %>" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Stock</label>
            <input type="number" name="stock" class="form-control"
                   value="<%= p.getStock() %>" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Image Path / URL</label>
            <input type="text" name="imagePath" class="form-control"
                   value="<%= p.getImagePath() %>">
        </div>

        <button type="submit" class="btn btn-primary">Update</button>
        <a href="${pageContext.request.contextPath}/products" class="btn btn-secondary">Cancel</a>
    </form>

    <% } %>

</div>

</body>
</html>
