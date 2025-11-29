<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Login</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5" style="max-width: 450px;">

    <h3 class="text-center mb-4">User Login</h3>

    <!-- Display error message -->
    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
    <div class="alert alert-danger"><%= error %></div>
    <% } %>

    <!-- Pre-fill email if login failed -->
    <%
        String emailValue = (String) request.getAttribute("email");
        if (emailValue == null) emailValue = "";
    %>

    <div class="card shadow-sm">
        <div class="card-body">

            <form action="${pageContext.request.contextPath}/login" method="post">

                <!-- Email -->
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" name="email" class="form-control"
                           value="<%= emailValue %>" required>
                </div>

                <!-- Password -->
                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" name="password" class="form-control" required>
                </div>

                <button type="submit" class="btn btn-primary w-100">Login</button>

            </form>

            <div class="text-center mt-3">
                Don’t have an account?
                <a href="${pageContext.request.contextPath}/register.jsp">Register</a>
            </div>

        </div>
    </div>

</div>

</body>
</html>
