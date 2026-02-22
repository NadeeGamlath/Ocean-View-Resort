<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Ocean View Resort | Login</title>
    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            height: 100vh;
            background: url("login-bg.webp") no-repeat center center fixed;
            background-size: cover;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .login-box {
            background: rgba(255,255,255,0.9);
            padding: 30px;
            width: 350px;
            border-radius: 10px;
            box-shadow: 0 0 15px rgba(0,0,0,0.3);
        }
        .login-box h2 {
            text-align: center;
            margin-bottom: 20px;
        }
        .login-box input {
            width: 93%;
            padding: 10px;
            margin: 8px 0;
        }
        .login-box button {
            width: 100%;
            padding: 10px;
            background: #0077b6;
            color: white;
            border: none;
            cursor: pointer;
            font-size: 16px;
        }
        .login-box button:hover {
            background: #023e8a;
        }
        .error {
            color: red;
            text-align: center;
            margin-top: 10px;
        }
    </style>
</head>
<body>
<div class="login-box">
    <h2>Ocean View Resort</h2>
    <form action="<%= request.getContextPath() %>/LoginServlet" method="post">
        <input type="text" name="username" placeholder="Username" required />
        <input type="password" name="password" placeholder="Password" required />
        <button type="submit">Login</button>
    </form>

    <%
String error = (String) session.getAttribute("loginError");
if (error != null) {
%>
    <div class="error">
        <%= error %>
    </div>
<%
    session.removeAttribute("loginError"); // clear after showing
}
%>
    
    
</div>
</body>
</html>
