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
    Object successObj = request.getAttribute("success");
    Object errorObj = request.getAttribute("error");
%>

<div class="container">
    <% if (successObj != null) { %>
        <div class="msg-success"><%= successObj.toString() %></div>
    <% } %>

    <% if (errorObj != null) { %>
        <div class="msg-error"><%= errorObj.toString() %></div>
    <% } %>
</div>

</body>
</html>