<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        margin: 0;
        padding: 0;
        background: #f8f9fa;
        color: #333;
        display: flex;
        align-items: center;
        justify-content: center;
        min-height: 100vh;
    }
    .login-container {
        width: 100%;
        max-width: 400px;
        padding: 20px;
    }
    .login-card {
        background: white;
        padding: 40px 30px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        border: 1px solid #e9ecef;
    }
    h1 {
        color: #2c3e50;
        text-align: center;
        margin-bottom: 30px;
        font-size: 1.8rem;
        font-weight: 600;
    }
    .form-group {
        margin-bottom: 20px;
    }
    label {
        display: block;
        margin-bottom: 5px;
        color: #495057;
        font-weight: 500;
    }
    input[type="text"],
    input[type="password"] {
        width: 100%;
        padding: 12px;
        border: 1px solid #ced4da;
        border-radius: 4px;
        font-size: 16px;
        transition: border-color 0.3s;
    }
    input[type="text"]:focus,
    input[type="password"]:focus {
        outline: none;
        border-color: #007bff;
        box-shadow: 0 0 0 2px rgba(0,123,255,0.1);
    }
    .btn {
        width: 100%;
        padding: 12px;
        background: #007bff;
        color: white;
        border: none;
        border-radius: 4px;
        font-size: 16px;
        font-weight: 500;
        cursor: pointer;
        transition: background 0.3s;
        margin-bottom: 15px;
    }
    .btn:hover {
        background: #0056b3;
    }
    .btn-secondary {
        background: #6c757d;
        text-decoration: none;
        display: block;
        text-align: center;
    }
    .btn-secondary:hover {
        background: #5a6268;
    }
    .alert {
        padding: 12px;
        margin-bottom: 20px;
        border-radius: 4px;
        background: #f8d7da;
        color: #721c24;
        border: 1px solid #f5c6cb;
    }
    .demo-info {
        background: #e7f3ff;
        padding: 15px;
        border-radius: 4px;
        margin-bottom: 20px;
        border: 1px solid #b8daff;
        font-size: 14px;
    }
    .demo-info strong {
        color: #004085;
    }
</style>
</head>
<body>
    <div class="login-container">
        <div class="login-card">
            <h1>Login</h1>
            
            <c:if test="${not empty message}">
                <div class="alert">
                    ${message}
                </div>
            </c:if>
            
            <div class="demo-info">
                <strong>Demo:</strong> admin/admin123 | manager/manager123 | user/user123
            </div>
            
            <form method="POST" action="${pageContext.request.contextPath}/login">
                <div class="form-group">
                    <label for="username">Username</label>
                    <input type="text" id="username" name="username" required>
                </div>
                
                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" required>
                </div>
                
                <button type="submit" class="btn">Login</button>
                <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">Home</a>
            </form>
        </div>
    </div>
</body>
</html>