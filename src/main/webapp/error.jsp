<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error</title>

    <style>
        body {
            font-family: Arial;
            background-color: #f8f8f8;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .error-box {
            background: white;
            padding: 30px;
            border-radius: 10px;
            text-align: center;
            box-shadow: 0px 0px 10px #ccc;
            width: 400px;
        }
        .error-title {
            font-size: 26px;
            color: #ff4d4d;
            font-weight: bold;
            margin-bottom: 10px;
        }
        .msg {
            font-size: 16px;
            margin-bottom: 20px;
        }
        .btn {
            padding: 10px 18px;
            background: #2d8cff;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            text-decoration: none;
            font-size: 15px;
        }
    </style>
</head>

<body>

    <div class="error-box">
        <div class="error-title">⚠ Error Occurred</div>

        <%
            String msg = (String) request.getAttribute("errorMessage");
            if (msg == null) {
                msg = "Something went wrong. Please try again later.";
            }
        %>

        <div class="msg"><%= msg %></div>

        <a href="index.jsp" class="btn">Go Back Home</a>
    </div>

</body>
</html>
