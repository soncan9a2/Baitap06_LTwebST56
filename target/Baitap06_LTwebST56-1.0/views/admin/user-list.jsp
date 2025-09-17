<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Management</title>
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
        max-width: 1400px;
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
        padding: 12px;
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
    .role-admin {
        background-color: #dc3545;
        color: white;
        padding: 4px 8px;
        border-radius: 4px;
        font-size: 12px;
    }
    .role-manager {
        background-color: #ffc107;
        color: #212529;
        padding: 4px 8px;
        border-radius: 4px;
        font-size: 12px;
    }
    .role-user {
        background-color: #17a2b8;
        color: white;
        padding: 4px 8px;
        border-radius: 4px;
        font-size: 12px;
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
            <h2 class="page-title">User Management</h2>
            
            <div class="toolbar">
                <form method="GET" action="${pageContext.request.contextPath}/admin/user/list" class="search-box">
                    <input type="text" name="search" placeholder="Search users..." value="${search}">
                    <button type="submit" class="btn btn-primary">Search</button>
                    <c:if test="${not empty search}">
                        <a href="${pageContext.request.contextPath}/admin/user/list" class="btn btn-primary">Clear</a>
                    </c:if>
                </form>
                
                <a href="${pageContext.request.contextPath}/admin/user/add" class="btn btn-success">Add New User</a>
            </div>
            
            <c:if test="${not empty userList}">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Avatar</th>
                            <th>Username</th>
                            <th>Full Name</th>
                            <th>Email</th>
                            <th>Role</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="user" items="${userList}">
                            <tr>
                                <td>${user.userId}</td>
                                <td>
                                    <c:if test="${not empty user.avatar}">
                                        <img src="${pageContext.request.contextPath}/uploads/users/${user.avatar}" 
                                             alt="Avatar" style="width: 40px; height: 40px; object-fit: cover; border-radius: 50%;" />
                                    </c:if>
                                    <c:if test="${empty user.avatar}">
                                        <div style="width: 40px; height: 40px; background-color: #ddd; border-radius: 50%; display: flex; align-items: center; justify-content: center; color: #666; font-size: 12px;">
                                            No
                                        </div>
                                    </c:if>
                                </td>
                                <td>${user.username}</td>
                                <td>${user.fullname}</td>
                                <td>${user.email}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${user.roleid == 3}">
                                            <span class="role-admin">Admin</span>
                                        </c:when>
                                        <c:when test="${user.roleid == 2}">
                                            <span class="role-manager">Manager</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="role-user">User</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <span class="${user.active ? 'status-active' : 'status-inactive'}">
                                        ${user.active ? 'Active' : 'Inactive'}
                                    </span>
                                </td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/admin/user/edit?id=${user.userId}" 
                                       class="btn btn-warning btn-sm">Edit</a>
                                    <a href="${pageContext.request.contextPath}/admin/user/delete?id=${user.userId}" 
                                       class="btn btn-danger btn-sm"
                                       onclick="return confirm('Are you sure you want to delete this user?')">Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:if>
            
            <c:if test="${empty userList}">
                <div class="no-data">
                    <p>No users found.</p>
                </div>
            </c:if>
        </div>
    </div>
</body>
</html>
