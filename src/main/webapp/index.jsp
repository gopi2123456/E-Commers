<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="style.css">
</head>
<body>


<%
    request.setAttribute("pageTitle", "Home - Mini E-Commerce Store");
%>

<jsp:include page="header.jsp"/>
<jsp:include page="message.jsp"/>

<div class="container" style="margin-top: 25px;">

    <!-- Hero Section -->
    <section class="hero">
        <div class="hero-box">
            <h1>Welcome to Mini E-Commerce Store</h1>
            <p>Your one-stop shop for amazing products at the best prices.</p>

            <a href="<%= request.getContextPath() %>/products" class="hero-btn">
                Shop Now
            </a>
        </div>
    </section>


    <!-- Featured Products -->
    <h2 class="section-title">Featured Products</h2>

    <div class="featured-grid">

        <!-- Product Card 1 -->
        <div class="product-card">
            <img src="https://smpl-prod-app-v2.gumlet.io/product_img/19555/1756792461_GAw.jpg" alt="Product 1">
            <h3>Wireless Headphones</h3>
            <p class="product-price">₹1,499</p>
            <a href="<%= request.getContextPath() %>/product?id=1" class="btn-view">View Details</a>
        </div>

        <!-- Product Card 2 -->
        <div class="product-card">
            <img src="https://smpl-prod-app-v2.gumlet.io/product_img/19596/1756983677_ytg.jpg" alt="Product 2">
            <h3>Smart Watch</h3>
            <p class="product-price">₹2,999</p>
            <a href="<%= request.getContextPath() %>/product?id=2" class="btn-view">View Details</a>
        </div>

        <!-- Product Card 3 -->
        <div class="product-card">
            <img src="https://smpl-prod-app-v2.gumlet.io/product_img/18898/1751016624_bmd.jpg" alt="Product 3">
            <h3>Bluetooth Speaker</h3>
            <p class="product-price">₹899</p>
            <a href="<%= request.getContextPath() %>/product?id=3" class="btn-view">View Details</a>
        </div>
        <!-- put this inside nav.jsp, e.g. after the Products link -->
       
        

    </div>

</div>

<jsp:include page="footer.jsp"/>

</body>
</html>