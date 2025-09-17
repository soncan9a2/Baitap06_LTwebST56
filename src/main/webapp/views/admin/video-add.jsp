<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Video</title>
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
    .form-group textarea,
    .form-group select {
        width: 100%;
        padding: 12px 15px;
        border: 2px solid #e9ecef;
        border-radius: 5px;
        font-size: 14px;
        transition: border-color 0.3s;
        box-sizing: border-box;
    }
    .form-group textarea {
        min-height: 100px;
        resize: vertical;
    }
    .form-group input:focus,
    .form-group textarea:focus,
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
            <h2 class="page-title">Add New Video</h2>
            
            <c:if test="${not empty message}">
                <div class="alert alert-danger">
                    ${message}
                </div>
            </c:if>
            
            <form method="POST" action="${pageContext.request.contextPath}/admin/video/add" enctype="multipart/form-data">
                <div class="form-group">
                    <label for="title">Title *</label>
                    <input type="text" id="title" name="title" required 
                           placeholder="Enter video title" value="${param.title}">
                </div>
                
                <div class="form-group">
                    <label for="description">Description</label>
                    <textarea id="description" name="description" 
                              placeholder="Enter video description">${param.description}</textarea>
                </div>
                
                <div class="form-group">
                    <label for="posterFile">Poster Image</label>
                    <input type="file" id="posterFile" name="posterFile" accept="image/*">
                    <small style="color: #666; font-size: 12px;">Upload JPG, PNG, GIF, or WEBP (max 50MB)</small>
                </div>
                
                <div class="form-group">
                    <label for="videoFile">Video File *</label>
                    <input type="file" id="videoFile" name="videoFile" accept="video/*" required>
                    <small style="color: #666; font-size: 12px;">Upload MP4, AVI, MOV, WMV, FLV, WEBM, MKV (max 500MB)</small>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label for="categoryId">Category</label>
                        <select id="categoryId" name="categoryId">
                            <option value="">Select Category</option>
                            <c:forEach var="category" items="${categories}">
                                <option value="${category.cateId}" 
                                        ${param.categoryId == category.cateId ? 'selected' : ''}>
                                    ${category.cateName}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label for="userId">User</label>
                        <select id="userId" name="userId">
                            <c:forEach var="user" items="${users}">
                                <option value="${user.userId}" 
                                        ${param.userId == user.userId ? 'selected' : ''}>
                                    ${user.username} (${user.fullname})
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                
                <div class="form-group">
                    <label class="checkbox-label">
                        <input type="checkbox" name="active" ${param.active == 'on' ? 'checked' : 'checked'}>
                        Active Status
                    </label>
                </div>
                
                <div class="form-actions">
                    <button type="submit" class="btn btn-primary">Add Video</button>
                    <a href="${pageContext.request.contextPath}/admin/video/list" class="btn btn-secondary">Cancel</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html>
