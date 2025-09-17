<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Video Management System</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        margin: 0;
        padding: 0;
        background: #f8f9fa;
        color: #333;
    }
    .container {
        max-width: 500px;
        margin: 80px auto;
        padding: 20px;
        text-align: center;
    }
    .card {
        background: white;
        padding: 40px 30px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        border: 1px solid #e9ecef;
    }
    h1 {
        color: #2c3e50;
        margin-bottom: 30px;
        font-size: 2rem;
        font-weight: 600;
    }
    .demo-section {
        background: #f8f9fa;
        padding: 20px;
        border-radius: 6px;
        margin: 20px 0;
        border: 1px solid #dee2e6;
    }
    .demo-section h3 {
        color: #495057;
        margin-bottom: 15px;
        font-size: 1.1rem;
        font-weight: 500;
    }
    .demo-accounts {
        display: grid;
        grid-template-columns: repeat(3, 1fr);
        gap: 12px;
    }
    .demo-account {
        background: white;
        padding: 12px 8px;
        border-radius: 4px;
        border: 1px solid #dee2e6;
    }
    .demo-account strong {
        color: #2c3e50;
        display: block;
        margin-bottom: 4px;
        font-size: 0.9rem;
    }
    .demo-account span {
        color: #6c757d;
        font-size: 0.8rem;
    }
    .btn {
        display: inline-block;
        padding: 12px 24px;
        background: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 4px;
        font-weight: 500;
        transition: background 0.3s;
        margin: 20px 5px 0 5px;
    }
    .btn:hover {
        background: #0056b3;
    }
    .btn-secondary {
        background: #6c757d;
    }
    .btn-secondary:hover {
        background: #5a6268;
    }
</style>
</head>
<body>
    <div class="container">
        <div class="card">
            <h1>Video Management</h1>
            
            <div class="demo-section">
                <h3>Demo Accounts</h3>
                <div class="demo-accounts">
                    <div class="demo-account">
                        <strong>Admin</strong>
                        <span>admin / admin123</span>
                    </div>
                    <div class="demo-account">
                        <strong>Manager</strong>
                        <span>manager / manager123</span>
                    </div>
                    <div class="demo-account">
                        <strong>User</strong>
                        <span>user / user123</span>
                    </div>
                </div>
            </div>
            
            <a href="login" class="btn">Login</a>
            <a href="admin/home" class="btn btn-secondary">Admin Panel</a>
        </div>
    </div>
</body>
</html>