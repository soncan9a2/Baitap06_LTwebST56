<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Video Management</title>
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
    .text-truncate {
        max-width: 200px;
        white-space: nowrap;
        overflow: hidden;
        text-overflow: ellipsis;
    }
    .no-data {
        text-align: center;
        color: #666;
        font-style: italic;
        padding: 40px;
    }
    
    .video-modal {
        display: none;
        position: fixed;
        z-index: 1000;
        left: 0;
        top: 0;
        width: 100%;
        height: 100%;
        background-color: rgba(0,0,0,0.8);
    }
    
    .video-modal-content {
        position: absolute;
        top: 50%;
        left: 50%;
        transform: translate(-50%, -50%);
        background: white;
        padding: 20px;
        border-radius: 8px;
        max-width: 80%;
        max-height: 80%;
    }
    
    .video-modal-close {
        position: absolute;
        top: 10px;
        right: 15px;
        font-size: 24px;
        color: #666;
        cursor: pointer;
        z-index: 1001;
    }
    
    .video-modal-close:hover {
        color: #000;
    }
    
    .video-thumbnail {
        cursor: pointer;
        transition: transform 0.2s;
    }
    
    .video-thumbnail:hover {
        transform: scale(1.05);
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
            <h2 class="page-title">Video Management</h2>
            
            <div class="toolbar">
                <form method="GET" action="${pageContext.request.contextPath}/admin/video/list" class="search-box">
                    <input type="text" name="search" placeholder="Search videos..." value="${search}">
                    <button type="submit" class="btn btn-primary">Search</button>
                    <c:if test="${not empty search}">
                        <a href="${pageContext.request.contextPath}/admin/video/list" class="btn btn-primary">Clear</a>
                    </c:if>
                </form>
                
                <a href="${pageContext.request.contextPath}/admin/video/add" class="btn btn-success">Add New Video</a>
            </div>
            
            <c:if test="${not empty videoList}">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Poster</th>
                            <th>Title</th>
                            <th>Video File</th>
                            <th>Category</th>
                            <th>User</th>
                            <th>Views</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="video" items="${videoList}">
                            <tr>
                                <td>${video.videoId}</td>
                                <td>
                                    <c:if test="${not empty video.poster}">
                                        <img src="${pageContext.request.contextPath}/uploads/videos/${video.poster}" 
                                             alt="Poster" style="width: 60px; height: 40px; object-fit: cover; border-radius: 4px;" />
                                    </c:if>
                                    <c:if test="${empty video.poster}">
                                        <div style="width: 60px; height: 40px; background-color: #ddd; border-radius: 4px; display: flex; align-items: center; justify-content: center; color: #666; font-size: 12px;">
                                            No poster
                                        </div>
                                    </c:if>
                                </td>
                                <td class="text-truncate">${video.title}</td>
                                <td>
                                    <c:if test="${not empty video.videoUrl}">
                                        <div style="position: relative;">
                                            <video width="120" height="80" controls style="border-radius: 4px;" class="video-thumbnail" onclick="openVideoModal('${video.videoId}', '${video.title}', '${pageContext.request.contextPath}/uploads/videos/${video.videoUrl}')">
                                                <source src="${pageContext.request.contextPath}/uploads/videos/${video.videoUrl}" type="video/mp4">
                                                Your browser does not support the video tag.
                                            </video>
                                            <div style="font-size: 11px; color: #666; margin-top: 2px;">
                                                <span style="color: green;">✓ ${video.videoUrl}</span>
                                            </div>
                                        </div>
                                    </c:if>
                                    <c:if test="${empty video.videoUrl}">
                                        <div style="width: 120px; height: 80px; background-color: #f0f0f0; border-radius: 4px; display: flex; align-items: center; justify-content: center; color: #666; font-size: 12px; border: 1px dashed #ccc;">
                                            <div style="text-align: center;">
                                                <div style="color: red; font-weight: bold;">✗ No video</div>
                                                <div style="font-size: 10px; margin-top: 4px;">Upload required</div>
                                            </div>
                                        </div>
                                    </c:if>
                                </td>
                                <td>${video.category != null ? video.category.cateName : 'N/A'}</td>
                                <td>${video.user != null ? video.user.username : 'N/A'}</td>
                                <td>${video.views}</td>
                                <td>
                                    <span class="${video.active ? 'status-active' : 'status-inactive'}">
                                        ${video.active ? 'Active' : 'Inactive'}
                                    </span>
                                </td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/admin/video/edit?id=${video.videoId}" 
                                       class="btn btn-warning btn-sm">Edit</a>
                                    <a href="${pageContext.request.contextPath}/admin/video/delete?id=${video.videoId}" 
                                       class="btn btn-danger btn-sm"
                                       onclick="return confirm('Are you sure you want to delete this video?')">Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:if>
            
            <c:if test="${empty videoList}">
                <div class="no-data">
                    <p>No videos found.</p>
                </div>
            </c:if>
        </div>
    </div>

    <!-- Video Modal -->
    <div id="videoModal" class="video-modal">
        <div class="video-modal-content">
            <span class="video-modal-close" onclick="closeVideoModal()">&times;</span>
            <h3 id="modalVideoTitle">Video Title</h3>
            <video id="modalVideo" width="100%" height="auto" controls style="max-width: 800px; max-height: 600px;">
                <source id="modalVideoSource" src="" type="video/mp4">
                Your browser does not support the video tag.
            </video>
        </div>
    </div>

    <script>
        function openVideoModal(videoId, title, videoUrl) {
            const modal = document.getElementById('videoModal');
            const modalTitle = document.getElementById('modalVideoTitle');
            const modalVideo = document.getElementById('modalVideo');
            const modalVideoSource = document.getElementById('modalVideoSource');
            
            modalTitle.textContent = title;
            modalVideoSource.src = videoUrl;
            modalVideo.load();
            modal.style.display = 'block';
            const tableVideos = document.querySelectorAll('table video');
            tableVideos.forEach(video => {
                video.pause();
            });
        }
        
        function closeVideoModal() {
            const modal = document.getElementById('videoModal');
            const modalVideo = document.getElementById('modalVideo');
            
            modal.style.display = 'none';
            modalVideo.pause();
        }
        
        window.onclick = function(event) {
            const modal = document.getElementById('videoModal');
            if (event.target === modal) {
                closeVideoModal();
            }
        }
        
        document.addEventListener('DOMContentLoaded', function() {
            const videos = document.querySelectorAll('table video');
            videos.forEach(video => {
                video.addEventListener('play', function() {
                    videos.forEach(otherVideo => {
                        if (otherVideo !== video) {
                            otherVideo.pause();
                        }
                    });
                });
            });
        });
    </script>
</body>
</html>
