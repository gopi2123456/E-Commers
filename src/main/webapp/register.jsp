<%@ page contentType="text/html;charset=UTF-8" language="java" import="com.codegnan.userdto.UserDto"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5" style="max-width: 500px;">

    <h3 class="text-center mb-4">User Registration</h3>

    <!-- Show errors if any -->
    <%
        java.util.List<String> errors = (java.util.List<String>) request.getAttribute("errors");
        if (errors != null) {
    %>
    <div class="alert alert-danger">
        <ul class="mb-0">
            <% for (String e : errors) { %>
                <li><%= e %></li>
            <% } %>
        </ul>
    </div>
    <% } %>

    <!-- Pre-fill user data if validation failed -->
    <%
        UserDto user= (UserDto) request.getAttribute("user");
        String name = (user != null) ? user.getName() : "";
        String email = (user != null) ? user.getEmail() : "";
        String mobile = (user != null) ? user.getMobile() : "";
        String address = (user != null) ? user.getAddress() : "";
    %>

    <div class="card shadow-sm">
        <div class="card-body">

            <form action="${pageContext.request.contextPath}/register" method="post">

                <!-- Name -->
                <div class="mb-3">
                    <label class="form-label">Full Name</label>
                    <input type="text" name="name" class="form-control"
                           value="<%= name %>" required>
                </div>

                <!-- Email -->
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" name="email" class="form-control"
                           value="<%= email %>" required>
                </div>

                <!-- Password -->
                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" name="password" class="form-control"
                           required>
                </div>

                <!-- Mobile -->
                <div class="mb-3">
                    <label class="form-label">Mobile</label>
                    <input type="text" name="mobile" class="form-control"
                           value="<%= mobile %>">
                </div>

                <!-- Address -->
                <div class="mb-3">
                    <label class="form-label">Address</label>
                    <textarea name="address" class="form-control" rows="3"><%= address %></textarea>
                </div>

                <button type="submit" class="btn btn-primary w-100">Register</button>

            </form>

            <div class="text-center mt-3">
                Already have an account?  
                <a href="${pageContext.request.contextPath}/login.jsp">Login</a>
            </div>
        </div>
    </div>

</div>

</body>
</html>
