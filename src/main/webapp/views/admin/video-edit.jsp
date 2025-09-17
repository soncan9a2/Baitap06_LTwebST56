<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Video</title>
    <style>
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f5f5f5;
            color: #333;
        }

        .navbar {
            background-color: #2c3e50;
            padding: 1rem 0;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }

        .nav-container {
            max-width: 1200px;
            margin: 0 auto;
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 0 20px;
        }

        .nav-brand {
            color: white;
            font-size: 1.5rem;
            font-weight: bold;
            text-decoration: none;
        }

        .nav-links {
            display: flex;
            gap: 20px;
        }

        .nav-links a {
            color: white;
            text-decoration: none;
            padding: 8px 16px;
            border-radius: 4px;
            transition: background-color 0.3s;
        }

        .nav-links a:hover {
            background-color: #34495e;
        }

        .container {
            max-width: 800px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .form-card {
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .form-header {
            margin-bottom: 30px;
            text-align: center;
        }

        .form-header h1 {
            color: #2c3e50;
            margin-bottom: 10px;
        }

        .form-group {
            margin-bottom: 20px;
        }

        .form-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }

        label {
            display: block;
            margin-bottom: 5px;
            font-weight: 500;
            color: #555;
        }

        input[type="text"],
        input[type="email"],
        input[type="password"],
        input[type="file"],
        textarea,
        select {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
            transition: border-color 0.3s;
        }

        input:focus,
        textarea:focus,
        select:focus {
            outline: none;
            border-color: #3498db;
        }

        textarea {
            resize: vertical;
            min-height: 100px;
        }

        .checkbox-label {
            display: flex;
            align-items: center;
            gap: 8px;
            cursor: pointer;
        }

        .checkbox-label input[type="checkbox"] {
            width: auto;
        }

        .btn-group {
            display: flex;
            gap: 10px;
            justify-content: center;
            margin-top: 30px;
        }

        .btn {
            padding: 12px 24px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 14px;
            text-decoration: none;
            display: inline-block;
            transition: background-color 0.3s;
        }

        .btn-primary {
            background-color: #3498db;
            color: white;
        }

        .btn-primary:hover {
            background-color: #2980b9;
        }

        .btn-secondary {
            background-color: #95a5a6;
            color: white;
        }

        .btn-secondary:hover {
            background-color: #7f8c8d;
        }

        .alert {
            padding: 12px;
            margin-bottom: 20px;
            border-radius: 4px;
        }

        .alert-danger {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }

        .current-image {
            margin-top: 10px;
            padding: 10px;
            background-color: #f8f9fa;
            border-radius: 4px;
        }

        .current-image img {
            max-width: 150px;
            max-height: 150px;
            border-radius: 4px;
            border: 1px solid #ddd;
        }

        small {
            display: block;
            margin-top: 5px;
            color: #666;
            font-size: 12px;
        }
    </style>
</head>
<body>
    <nav class="navbar">
        <div class="nav-container">
            <a href="${pageContext.request.contextPath}/admin/home" class="nav-brand">Admin Panel</a>
            <div class="nav-links">
                <a href="${pageContext.request.contextPath}/admin/home">Dashboard</a>
                <a href="${pageContext.request.contextPath}/admin/category/list">Categories</a>
                <a href="${pageContext.request.contextPath}/admin/user/list">Users</a>
                <a href="${pageContext.request.contextPath}/admin/video/list">Videos</a>
                <a href="${pageContext.request.contextPath}/logout">Logout</a>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="form-card">
            <div class="form-header">
                <h1>Edit Video</h1>
                <p>Update video information</p>
            </div>

            <c:if test="${not empty message}">
                <div class="alert alert-danger">
                    ${message}
                </div>
            </c:if>
            
            <form method="POST" action="${pageContext.request.contextPath}/admin/video/edit" enctype="multipart/form-data">
                <input type="hidden" name="videoid" value="${video.videoId}">
                
                <div class="form-group">
                    <label for="title">Title *</label>
                    <input type="text" id="title" name="title" required 
                           placeholder="Enter video title" value="${video.title}">
                </div>
                
                <div class="form-group">
                    <label for="description">Description</label>
                    <textarea id="description" name="description" 
                              placeholder="Enter video description">${video.description}</textarea>
                </div>
                
                <div class="form-group">
                    <label for="posterFile">Poster Image</label>
                    <input type="file" id="posterFile" name="posterFile" accept="image/*">
                    <small>Upload JPG, PNG, GIF, or WEBP (max 50MB)</small>
                    
                    <c:if test="${not empty video.poster}">
                        <div class="current-image">
                            <strong>Current poster:</strong><br>
                            <img src="${pageContext.request.contextPath}/uploads/videos/${video.poster}" 
                                 alt="Current poster" />
                            <br><small>File: ${video.poster}</small>
                        </div>
                    </c:if>
                </div>
                
                <div class="form-group">
                    <label for="videoFile">Video File</label>
                    <input type="file" id="videoFile" name="videoFile" accept="video/*">
                    <small>Upload MP4, AVI, MOV, WMV, FLV, WEBM, MKV (max 500MB)</small>
                    
                    <c:if test="${not empty video.videoUrl}">
                        <div class="current-image">
                            <strong>Current video:</strong><br>
                            <video width="300" height="200" controls>
                                <source src="${pageContext.request.contextPath}/uploads/videos/${video.videoUrl}" type="video/mp4">
                                Your browser does not support the video tag.
                            </video>
                            <br><small>File: ${video.videoUrl}</small>
                        </div>
                    </c:if>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label for="categoryId">Category</label>
                        <select id="categoryId" name="categoryId">
                            <option value="">-- Select Category --</option>
                            <c:forEach var="category" items="${categories}">
                                <option value="${category.cateId}" 
                                        ${video.category.cateId == category.cateId ? 'selected' : ''}>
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
                                        ${video.user.userId == user.userId ? 'selected' : ''}>
                                    ${user.username} (${user.fullname})
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                
                <div class="form-group">
                    <label class="checkbox-label">
                        <input type="checkbox" name="active" ${video.active ? 'checked' : ''}>
                        Active Status
                    </label>
                </div>
                
                <div class="btn-group">
                    <button type="submit" class="btn btn-primary">Update Video</button>
                    <a href="${pageContext.request.contextPath}/admin/video/list" class="btn btn-secondary">Cancel</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html>
