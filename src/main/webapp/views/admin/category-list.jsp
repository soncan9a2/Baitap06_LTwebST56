<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Category Management</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        margin: 0;
        padding: 0;
        background-color: #f8f9fa;
    }
    .header {
        background: #2c3e50;
        color: white;
        padding: 15px 20px;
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
        border-right: 1px solid #dee2e6;
        transition: all 0.3s;
    }
    .navbar a:hover {
        background: #007bff;
        color: white;
    }
    .navbar a.active {
        background: #007bff;
        color: white;
    }
    .container {
        max-width: 1200px;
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
    .toolbar {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 25px;
        flex-wrap: wrap;
        gap: 15px;
    }
    .search-box {
        display: flex;
        gap: 10px;
    }
    .search-box input {
        padding: 10px 15px;
        border: 2px solid #e9ecef;
        border-radius: 5px;
        font-size: 14px;
        min-width: 250px;
    }
    .btn {
        padding: 10px 20px;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        text-decoration: none;
        font-size: 14px;
        transition: all 0.3s;
        display: inline-block;
    }
    .btn-primary {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: white;
    }
    .btn-primary:hover {
        transform: translateY(-2px);
        box-shadow: 0 4px 8px rgba(0,0,0,0.2);
    }
    .btn-success {
        background-color: #28a745;
        color: white;
    }
    .btn-warning {
        background-color: #ffc107;
        color: #212529;
    }
    .btn-danger {
        background-color: #dc3545;
        color: white;
    }
    .btn-sm {
        padding: 6px 12px;
        font-size: 12px;
    }
    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 20px;
    }
    th, td {
        padding: 15px;
        text-align: left;
        border-bottom: 1px solid #dee2e6;
    }
    th {
        background-color: #f8f9fa;
        font-weight: 600;
        color: #495057;
    }
    tr:hover {
        background-color: #f8f9fa;
    }
    .status-active {
        color: #28a745;
        font-weight: bold;
    }
    .status-inactive {
        color: #dc3545;
        font-weight: bold;
    }
    .no-data {
        text-align: center;
        color: #666;
        font-style: italic;
        padding: 40px;
    }
</style>
</head>
<body>
    <div class="header">
        <h1>Admin Panel</h1>
    </div>
    
    <nav class="navbar">
        <a href="${pageContext.request.contextPath}/admin/home">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/category/list" class="active">Categories</a>
        <a href="${pageContext.request.contextPath}/admin/user/list">Users</a>
        <a href="${pageContext.request.contextPath}/admin/video/list">Videos</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </nav>
    
    <div class="container">
        <div class="content-card">
            <h2 class="page-title">Categories</h2>
            
            <div class="toolbar">
                <form method="GET" action="${pageContext.request.contextPath}/admin/category/list" class="search-box">
                    <input type="text" name="search" placeholder="Search categories..." value="${search}">
                    <button type="submit" class="btn btn-primary">Search</button>
                    <c:if test="${not empty search}">
                        <a href="${pageContext.request.contextPath}/admin/category/list" class="btn btn-primary">Clear</a>
                    </c:if>
                </form>
                
                <a href="${pageContext.request.contextPath}/admin/category/add" class="btn btn-success">Add Category</a>
            </div>
            
            <c:if test="${not empty cateList}">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Icon</th>
                            <th>Name</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="category" items="${cateList}">
                            <tr>
                                <td>${category.cateId}</td>
                                <td>
                                    <c:if test="${not empty category.icons}">
                                        <img src="${pageContext.request.contextPath}/uploads/categories/${category.icons}" 
                                             alt="Icon" style="width: 40px; height: 40px; object-fit: cover; border-radius: 4px;" />
                                    </c:if>
                                    <c:if test="${empty category.icons}">
                                        <span style="color: #999;">No icon</span>
                                    </c:if>
                                </td>
                                <td>${category.cateName}</td>
                                <td>
                                    <span class="${category.status ? 'status-active' : 'status-inactive'}">
                                        ${category.status ? 'Active' : 'Inactive'}
                                    </span>
                                </td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/admin/category/edit?id=${category.cateId}" 
                                       class="btn btn-warning btn-sm">Edit</a>
                                    <a href="${pageContext.request.contextPath}/admin/category/delete?id=${category.cateId}" 
                                       class="btn btn-danger btn-sm"
                                       onclick="return confirm('Are you sure you want to delete this category?')">Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:if>
            
            <c:if test="${empty cateList}">
                <div class="no-data">
                    <p>No categories found.</p>
                </div>
            </c:if>
        </div>
    </div>
</body>
</html>
