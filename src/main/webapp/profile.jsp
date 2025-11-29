<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.codegnan.userdto.UserDto" %>

<%
    // Check if user is logged in
    UserDto currentUser = (UserDto) session.getAttribute("currentUser");
    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    // Read feedback from servlet (optional)
    String success = (String) request.getAttribute("success");
    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
    <title>User Profile</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

<div class="container mt-5" style="max-width: 600px;">

    <h3 class="text-center mb-4">My Profile</h3>

    <!-- Success message -->
    <% if (success != null) { %>
        <div class="alert alert-success"><%= success %></div>
    <% } %>

    <!-- Error message -->
    <% if (error != null) { %>
        <div class="alert alert-danger"><%= error %></div>
    <% } %>

    <div class="card shadow-sm">
        <div class="card-body">

            <form action="${pageContext.request.contextPath}/profile/update" method="post">

                <!-- Name -->
                <div class="mb-3">
                    <label class="form-label">Full Name</label>
                    <input type="text"
                           name="name"
                           value="<%= currentUser.getName() %>"
                           class="form-control"
                           required>
                </div>

                <!-- Email -->
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email"
                           name="email"
                           value="<%= currentUser.getEmail() %>"
                           class="form-control"
                           required>
                </div>

                <!-- Mobile -->
                <div class="mb-3">
                    <label class="form-label">Mobile</label>
                    <input type="text"
                           name="mobile"
                           value="<%= currentUser.getMobile() != null ? currentUser.getMobile() : "" %>"
                           class="form-control">
                </div>

                <!-- Address -->
                <div class="mb-3">
                    <label class="form-label">Address</label>
                    <textarea name="address"
                              class="form-control"
                              rows="3"><%= currentUser.getAddress() != null ? currentUser.getAddress() : "" %></textarea>
                </div>

                 <a href="${pageContext.request.contextPath}/dashboard.jsp"><button class="btn btn-primary w-100" type="submit">
                   Save Changes
                </button></a>

            </form>

            <div class="text-center mt-3">
                <a href="${pageContext.request.contextPath}/dashboard.jsp">Back to Dashboard</a>
            </div>

        </div>
    </div>
</div>

</body>
</html>
