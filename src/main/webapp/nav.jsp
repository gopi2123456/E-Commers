<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Navigation</title>
<link rel="stylesheet" href="style.css">

<!-- Small inline CSS for avatar only -->
<style>
/* small circular letter avatar used in navbar */
.nav-avatar {
    display:inline-flex;
    align-items:center;
    justify-content:center;
    width:32px;
    height:32px;
    border-radius:50%;
    background:#d63384; /* pink-ish, change if you want */
    color:#fff;
    font-weight:700;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    text-decoration:none;
    margin-right:8px;
    box-shadow: 0 1px 3px rgba(0,0,0,0.12);
}
.nav-right a { margin-left:8px; margin-right:8px; text-decoration:none; }
</style>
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
        if (v != null)
            userFullName = v.toString();
    } catch (Exception ignored) {
    }

    try {
        java.lang.reflect.Method m2 = userObj.getClass().getMethod("getRole");
        Object r = m2.invoke(userObj);
        if (r != null)
            userRole = r.toString();
    } catch (Exception ignored) {
    }
}
%>

<nav class="main-nav">
    <div class="container">

        <a href="<%=request.getContextPath()%>/index.jsp">Home</a>
        <a href="<%=request.getContextPath()%>/products">Products</a>

        <form action="<%=request.getContextPath()%>/products" method="get"
              class="nav-search-form" style="display: inline-block;">
            <input type="search" name="q" placeholder="Search products..."
                   value="<%=request.getParameter("q") != null ? request.getParameter("q") : ""%>"
                   aria-label="Search products" autocomplete="off">
            <button type="submit" class="nav-search-btn">Search</button>
        </form>

        <%
        if (userObj != null) {
        %>
            <a href="<%=request.getContextPath()%>/cart">My Cart</a>
            <a href="<%=request.getContextPath()%>/orders">My Orders</a>
        <%
        }
        %>

        <%
        if ("ADMIN".equalsIgnoreCase(userRole)) {
        %>
            <a href="<%=request.getContextPath()%>/admin/products">Admin: Products</a>
            <a href="<%=request.getContextPath()%>/admin/orders">Admin: Orders</a>
        <%
        }
        %>

        <span class="nav-right">
            <%
             if (userObj == null) {
            %>
                <a href="<%=request.getContextPath()%>/login.jsp">Login</a>
                <a href="<%=request.getContextPath()%>/register.jsp">Register</a>
                <a href="<%=request.getContextPath()%>/profile.jsp">Profile</a>
                
            <%
             } else {
                 // compute avatar letter (first char of full name) safely
                 String avatarLetter = "U";
                 if (userFullName != null && !userFullName.trim().isEmpty()) {
                     avatarLetter = userFullName.trim().substring(0,1).toUpperCase();
                 }
            %>

                <!-- Clickable avatar that redirects to dashboard.jsp -->
                <a class="nav-avatar" href="<%=request.getContextPath()%>/dashboard.jsp" title="<%= userFullName != null ? userFullName : "User" %>">
                    <%= avatarLetter %>
                </a>

                <span class="nav-user">Hello, <%=(userFullName != null ? userFullName : "User")%></span>
                <a href="<%=request.getContextPath()%>/auth?action=logout">Logout</a>

            <%
             }
             %>
        </span>

    </div>
</nav>

</body>
</html>
