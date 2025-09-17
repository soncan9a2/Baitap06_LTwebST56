<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        margin: 0;
        padding: 0;
        background: #f8f9fa;
        color: #333;
    }
    .header {
        background: #2c3e50;
        color: white;
        padding: 15px 20px;
        box-shadow: 0 2px 4px rgba(0,0,0,0.1);
    }
    .header h1 {
        margin: 0;
        font-size: 1.5rem;
        font-weight: 600;
    }
    .navbar {
        background: white;
        display: flex;
        border-bottom: 1px solid #dee2e6;
    }
    .navbar a {
        color: #495057;
        text-decoration: none;
        padding: 15px 20px;
        transition: all 0.3s;
        border-right: 1px solid #dee2e6;
    }
    .navbar a:hover {
        background: #007bff;
        color: white;
    }
    .container {
        max-width: 1200px;
        margin: 30px auto;
        padding: 0 20px;
    }
    .welcome-section {
        background: white;
        padding: 30px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        margin-bottom: 30px;
        text-align: center;
        border: 1px solid #e9ecef;
    }
    .stats-grid {
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
        gap: 20px;
    }
    .stat-card {
        background: white;
        padding: 25px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        text-align: center;
        border: 1px solid #e9ecef;
        border-left: 4px solid #007bff;
    }
    .stat-number {
        font-size: 2.5rem;
        font-weight: 600;
        color: #2c3e50;
        margin-bottom: 5px;
    }
    .stat-label {
        color: #6c757d;
        font-size: 1rem;
    }
    h2 {
        color: #2c3e50;
        margin-bottom: 10px;
        font-weight: 600;
    }
    .user-info {
        color: #6c757d;
    }
</style>
</head>
<body>
    <div class="header">
        <h1>Admin Panel</h1>
    </div>
    
    <nav class="navbar">
        <a href="${pageContext.request.contextPath}/admin/home">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/category/list">Categories</a>
        <a href="${pageContext.request.contextPath}/admin/user/list">Users</a>
        <a href="${pageContext.request.contextPath}/admin/video/list">Videos</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </nav>
    
    <div class="container">
        <div class="welcome-section">
            <h2>Welcome, ${user.fullname}!</h2>
            <p class="user-info">Role: ${user.roleid == 3 ? 'Admin' : (user.roleid == 2 ? 'Manager' : 'User')}</p>
        </div>
        
        <div class="stats-grid">
            <div class="stat-card">
                <div class="stat-number">${categoryCount}</div>
                <div class="stat-label">Categories</div>
            </div>
            
            <div class="stat-card">
                <div class="stat-number">${userCount}</div>
                <div class="stat-label">Users</div>
            </div>
            
            <div class="stat-card">
                <div class="stat-number">${videoCount}</div>
                <div class="stat-label">Videos</div>
            </div>
        </div>
    </div>
</body>
</html>