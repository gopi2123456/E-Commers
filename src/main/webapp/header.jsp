<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= (request.getAttribute("pageTitle") != null) ? request.getAttribute("pageTitle") : "Storefront" %></title>

    <!-- link to external CSS -->
    <link rel="stylesheet" href="style.css">
</head>
<body>

<header class="main-header">
    <div class="container">
        <h2>Mini E-Commerce Store</h2>
    </div>
</header>

<jsp:include page="nav.jsp"/>
