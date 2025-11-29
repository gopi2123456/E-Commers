<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.codegnan.userdto.UserDto" %>
<%
    // Check session for authenticated user
    UserDto currentUser = (UserDto) session.getAttribute("currentUser");
    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">

    <!-- Added CSS to equalize card heights and keep buttons visible -->
    <style>
        /* Ensure the rows stretch child columns to same height */
        .row-eq-height {
          display: flex;
          flex-wrap: wrap;
          gap: 1rem;
        }

        /* Make each column a flex column so inner cards can stretch */
        .row-eq-height > .col-md-4,
        .row-eq-height > .col-md-8 {
          display: flex;
          flex-direction: column;
        }

        /* Make cards fill the column height */
        .row-eq-height .card {
          display: flex;
          flex-direction: column;
          height: 100%;
        }

        /* Card body arranges content vertically and pushes actions to bottom */
        .row-eq-height .card .card-body {
          display: flex;
          flex-direction: column;
          justify-content: space-between;
          gap: 1rem;
        }

        /* Make quick-stat numbers larger and centered */
        .quick-stat .display-6 {
          font-size: 2.25rem;
          line-height: 1;
        }

        /* Ensure action buttons are visible and full width on small cards */
        .card .card-actions .btn {
          width: 100%;
        }

        /* Small screens: stack layout nicely */
        @media (max-width: 767px) {
          .row-eq-height {
            display: block;
          }
          .row-eq-height > div {
            display: block;
          }
        }
    </style>
</head>
<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/dashboard.jsp">MyShop</a>

        <div class="collapse navbar-collapse">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/products">Products</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/ProductAdd.jsp">Add Product</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/profile.jsp">Profile</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<div class="container mt-5">

    <div class="row">
        <!-- Left column: main content -->
        <div class="col-md-8 d-flex flex-column">

            <div class="card mb-4 shadow-sm">
                <div class="card-body">
                    <h4 class="card-title">Welcome, <%= currentUser.getName() != null ? currentUser.getName() : "User" %>!</h4>
                    <p class="card-text text-muted">Logged in as: <strong><%= currentUser.getEmail() %></strong></p>

                    
                </div>
            </div>

            <!-- Quick info / placeholders - use row-eq-height to force equal heights -->
            <div class="row-eq-height">
                <div class="col-md-4">
                    <div class="card text-center p-3 shadow-sm quick-stat">
                        <div class="card-body">
                            <div>
                                <h5 class="mb-1">Products</h5>
                                <p class="display-6 mb-0 text-primary">—</p>
                            </div>
                            <small class="text-muted">Click View Products to see list</small>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card text-center p-3 shadow-sm quick-stat">
                        <div class="card-body">
                            <div>
                                <h5 class="mb-1">Orders</h5>
                                <p class="display-6 mb-0 text-primary">—</p>
                            </div>
                            <small class="text-muted">If you implement orders</small>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card text-center p-3 shadow-sm quick-stat">
                        <div class="card-body">
                            <div>
                                <h5 class="mb-1">Profile</h5>
                                <p class="mb-0"><a href="${pageContext.request.contextPath}/profile.jsp">View / Edit</a></p>
                            </div>
                            <small class="text-muted">&nbsp;</small>
                        </div>
                    </div>
                </div>
            </div>

        </div>

        <!-- Right column: account + tips -->
        <div class="col-md-4 d-flex flex-column">
            <div class="card shadow-sm mb-3" style="flex: 0 0 auto;">
                <div class="card-header">
                    Account
                </div>
                <div class="card-body d-flex flex-column justify-content-between">
                    <div>
                        <p><strong>Name:</strong> <%= currentUser.getName() %></p>
                        <p><strong>Email:</strong> <%= currentUser.getEmail() %></p>
                        <p><strong>Mobile:</strong> <%= currentUser.getMobile() != null ? currentUser.getMobile() : "-" %></p>
                    </div>

                    <div class="card-actions">
                        <a class="btn btn-sm btn-outline-secondary w-100 mb-2" href="${pageContext.request.contextPath}/profile.jsp">Edit Profile</a>
                        <a class="btn btn-sm btn-danger w-100" href="${pageContext.request.contextPath}/logout">Logout</a>
                    </div>
                </div>
            </div>

            <div class="card shadow-sm" style="flex: 1 1 auto;">
                <div class="card-body">
                    <h6 class="mb-2">Tips</h6>
                    <ul class="small mb-0">
                        <li>Use <strong>Products</strong> to manage your items.</li>
                        <li>Use <strong>Add Product</strong> to create new entries.</li>
                        <li>Implement an <strong>AuthFilter</strong> to protect pages.</li>
                    </ul>
                </div>
            </div>
        </div>
    </div>

</div>

</body>
</html>
