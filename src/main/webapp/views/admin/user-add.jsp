<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add User</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        margin: 0;
        padding: 0;
        background-color: #f8f9fa;
    }
    .header {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: white;
        padding: 20px;
        box-shadow: 0 2px 4px rgba(0,0,0,0.1);
    }
    .header h1 {
        margin: 0;
        font-size: 28px;
        font-weight: 300;
    }
    .navbar {
        background-color: #343a40;
        padding: 0;
        display: flex;
        box-shadow: 0 2px 4px rgba(0,0,0,0.1);
    }
    .navbar a {
        color: #fff;
        text-decoration: none;
        padding: 15px 20px;
        transition: background-color 0.3s;
        border-right: 1px solid #495057;
    }
    .navbar a:hover {
        background-color: #495057;
    }
    .container {
        max-width: 800px;
        margin: 30px auto;
        padding: 0 20px;
    }
    .content-card {
        background: white;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0 4px 6px rgba(0,0,0,0.1);
    }
    .page-title {
        color: #333;
        margin-bottom: 20px;
        font-size: 24px;
        font-weight: 500;
    }
    .form-row {
        display: grid;
        grid-template-columns: 1fr 1fr;
        gap: 20px;
        margin-bottom: 20px;
    }
    .form-group {
        margin-bottom: 20px;
    }
    .form-group label {
        display: block;
        margin-bottom: 8px;
        font-weight: 500;
        color: #333;
    }
    .form-group input[type="text"],
    .form-group input[type="email"],
    .form-group input[type="password"],
    .form-group select {
        width: 100%;
        padding: 12px 15px;
        border: 2px solid #e9ecef;
        border-radius: 5px;
        font-size: 14px;
        transition: border-color 0.3s;
        box-sizing: border-box;
    }
    .form-group input:focus,
    .form-group select:focus {
        outline: none;
        border-color: #667eea;
    }
    .form-group input[type="checkbox"] {
        margin-right: 8px;
        transform: scale(1.2);
    }
    .checkbox-label {
        display: flex;
        align-items: center;
        cursor: pointer;
    }
    .btn {
        padding: 12px 24px;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        text-decoration: none;
        font-size: 14px;
        transition: all 0.3s;
        display: inline-block;
        margin-right: 10px;
    }
    .btn-primary {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: white;
    }
    .btn-primary:hover {
        transform: translateY(-2px);
        box-shadow: 0 4px 8px rgba(0,0,0,0.2);
    }
    .btn-secondary {
        background-color: #6c757d;
        color: white;
    }
    .btn-secondary:hover {
        background-color: #5a6268;
    }
    .alert {
        padding: 15px;
        margin-bottom: 20px;
        border-radius: 5px;
    }
    .alert-danger {
        background-color: #f8d7da;
        color: #721c24;
        border: 1px solid #f5c6cb;
    }
    .form-actions {
        margin-top: 30px;
    }
</style>
</head>
<body>
    <div class="header">
        <h1>Admin Dashboard</h1>
    </div>
    
    <nav class="navbar">
        <a href="${pageContext.request.contextPath}/admin/home">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/category/list">Categories</a>
        <a href="${pageContext.request.contextPath}/admin/user/list">Users</a>
        <a href="${pageContext.request.contextPath}/admin/video/list">Videos</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </nav>
    
    <div class="container">
        <div class="content-card">
            <h2 class="page-title">Add New User</h2>
            
            <c:if test="${not empty message}">
                <div class="alert alert-danger">
                    ${message}
                </div>
            </c:if>
            
            <form method="POST" action="${pageContext.request.contextPath}/admin/user/add" enctype="multipart/form-data">
                <div class="form-row">
                    <div class="form-group">
                        <label for="username">Username *</label>
                        <input type="text" id="username" name="username" required 
                               placeholder="Enter username" value="${param.username}">
                    </div>
                    
                    <div class="form-group">
                        <label for="password">Password *</label>
                        <input type="password" id="password" name="password" required 
                               placeholder="Enter password">
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label for="fullname">Full Name</label>
                        <input type="text" id="fullname" name="fullname" 
                               placeholder="Enter full name" value="${param.fullname}">
                    </div>
                    
                    <div class="form-group">
                        <label for="email">Email</label>
                        <input type="email" id="email" name="email" 
                               placeholder="Enter email" value="${param.email}">
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label for="phone">Phone</label>
                        <input type="text" id="phone" name="phone" 
                               placeholder="Enter phone number" value="${param.phone}">
                    </div>
                    
                    <div class="form-group">
                        <label for="roleid">Role</label>
                        <select id="roleid" name="roleid">
                            <option value="1" ${param.roleid == '1' ? 'selected' : ''}>User</option>
                            <option value="2" ${param.roleid == '2' ? 'selected' : ''}>Manager</option>
                            <option value="3" ${param.roleid == '3' ? 'selected' : ''}>Admin</option>
                        </select>
                    </div>
                </div>
                
                <div class="form-group">
                    <label for="avatarFile">Avatar Image</label>
                    <input type="file" id="avatarFile" name="avatarFile" accept="image/*">
                    <small style="color: #666; font-size: 12px;">Upload JPG, PNG, GIF, or WEBP (max 10MB)</small>
                </div>
                
                <div class="form-group">
                    <label class="checkbox-label">
                        <input type="checkbox" name="active" ${param.active == 'on' ? 'checked' : 'checked'}>
                        Active Status
                    </label>
                </div>
                
                <div class="form-actions">
                    <button type="submit" class="btn btn-primary">Add User</button>
                    <a href="${pageContext.request.contextPath}/admin/user/list" class="btn btn-secondary">Cancel</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html>
