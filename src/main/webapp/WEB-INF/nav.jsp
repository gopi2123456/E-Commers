<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%
    Object userObj = session.getAttribute("user");
    String userFullName = null;
    String userRole = null;
    if (userObj != null) {
        try {
            java.lang.reflect.Method m = userObj.getClass().getMethod("getFullName");
            Object v = m.invoke(userObj);
            if (v != null) userFullName = v.toString();
        } catch (Exception ignored) { }

        try {
            java.lang.reflect.Method m2 = userObj.getClass().getMethod("getRole");
            Object r = m2.invoke(userObj);
            if (r != null) userRole = r.toString();
        } catch (Exception ignored) { }
    }
%>

<nav class="main-nav">
    <div class="container">

        <a href="<%= request.getContextPath() %>/index.jsp">Home</a>
        <a href="<%= request.getContextPath() %>/products">Products</a>

        <% if (userObj != null) { %>
            <a href="<%= request.getContextPath() %>/cart">My Cart</a>
            <a href="<%= request.getContextPath() %>/orders">My Orders</a>
        <% } %>

        <% if ("ADMIN".equalsIgnoreCase(userRole)) { %>
            <a href="<%= request.getContextPath() %>/admin/products">Admin: Products</a>
            <a href="<%= request.getContextPath() %>/admin/orders">Admin: Orders</a>
        <% } %>

        <span class="nav-right">
            <% if (userObj == null) { %>
                <a href="<%= request.getContextPath() %>/login.jsp">Login</a>
                <a href="<%= request.getContextPath() %>/register.jsp">Register</a>
            <% } else { %>
                <span class="nav-user">Hello, <%= (userFullName != null ? userFullName : "User") %></span>
                <a href="<%= request.getContextPath() %>/auth?action=logout">Logout</a>
            <% } %>
        </span>

    </div>
</nav>

</body>
</html>