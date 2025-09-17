package vn.iostar.controllers.admin;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import vn.iostar.entity.Category;
import vn.iostar.entity.User;
import vn.iostar.entity.Video;
import vn.iostar.services.CategoryService;
import vn.iostar.services.UserService;
import vn.iostar.services.VideoService;
import vn.iostar.services.impl.CategoryServiceImpl;
import vn.iostar.services.impl.UserServiceImpl;
import vn.iostar.services.impl.VideoServiceImpl;
import vn.iostar.utils.Constant;
import vn.iostar.utils.UploadUtils;

@WebServlet(urlPatterns = { "/admin/video/edit" })
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 500,      // 500MB for video files
    maxRequestSize = 1024 * 1024 * 600    // 600MB
)
public class VideoEditController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    VideoService videoService = new VideoServiceImpl();
    CategoryService categoryService = new CategoryServiceImpl();
    UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        HttpSession session = req.getSession();
        User currentUser = (User) session.getAttribute("user");
        
        if (currentUser == null || currentUser.getRoleid() != Constant.ROLE_ADMIN) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Video video = videoService.findById(id);
            
            if (video == null) {
                req.setAttribute("message", "Không tìm thấy video!");
                resp.sendRedirect(req.getContextPath() + "/admin/video/list");
                return;
            }
            
            // Load categories and users for dropdowns
            List<Category> categories = categoryService.findAll();
            List<User> users = userService.findAll();
            
            req.setAttribute("video", video);
            req.setAttribute("categories", categories);
            req.setAttribute("users", users);
            
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-edit.jsp");
            dispatcher.forward(req, resp);
            
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/video/list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        HttpSession session = req.getSession();
        User currentUser = (User) session.getAttribute("user");
        
        if (currentUser == null || currentUser.getRoleid() != Constant.ROLE_ADMIN) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        try {
            int id = Integer.parseInt(req.getParameter("videoid"));
            String title = req.getParameter("title");
            String description = req.getParameter("description");
            String categoryIdParam = req.getParameter("categoryId");
            String userIdParam = req.getParameter("userId");
            String activeParam = req.getParameter("active");

            if (title == null || title.trim().isEmpty()) {
                Video video = videoService.findById(id);
                List<Category> categories = categoryService.findAll();
                List<User> users = userService.findAll();
                req.setAttribute("video", video);
                req.setAttribute("categories", categories);
                req.setAttribute("users", users);
                req.setAttribute("message", "Title is required!");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-edit.jsp");
                dispatcher.forward(req, resp);
                return;
            }

            Video video = videoService.findById(id);
            if (video != null) {
                String posterFileName = video.getPoster();
                Part posterPart = req.getPart("posterFile");
                
                if (posterPart != null && posterPart.getSize() > 0) {
                    if (!UploadUtils.isValidImage(posterPart)) {
                        List<Category> categories = categoryService.findAll();
                        List<User> users = userService.findAll();
                        req.setAttribute("video", video);
                        req.setAttribute("categories", categories);
                        req.setAttribute("users", users);
                        req.setAttribute("message", "Please select a valid image file for poster (JPG, PNG, GIF, WEBP)!");
                        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-edit.jsp");
                        dispatcher.forward(req, resp);
                        return;
                    }
                    
                    if (posterFileName != null && !posterFileName.isEmpty()) {
                        String webappPath = getServletContext().getRealPath("");
                        UploadUtils.deleteFile(posterFileName, webappPath + "/uploads/videos");
                    }
                    
                    String webappPath = getServletContext().getRealPath("");
                    posterFileName = UploadUtils.saveVideoFile(posterPart, webappPath);
                }

                String videoFileName = video.getVideoUrl();
                Part videoPart = req.getPart("videoFile");
                
                if (videoPart != null && videoPart.getSize() > 0) {
                    if (!UploadUtils.isValidVideo(videoPart)) {
                        List<Category> categories = categoryService.findAll();
                        List<User> users = userService.findAll();
                        req.setAttribute("video", video);
                        req.setAttribute("categories", categories);
                        req.setAttribute("users", users);
                        req.setAttribute("message", "Please select a valid video file (MP4, AVI, MOV, WMV, FLV, WEBM, MKV)!");
                        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-edit.jsp");
                        dispatcher.forward(req, resp);
                        return;
                    }
                    
                    if (videoFileName != null && !videoFileName.isEmpty()) {
                        String webappPath = getServletContext().getRealPath("");
                        UploadUtils.deleteFile(videoFileName, webappPath + "/uploads/videos");
                    }
                    
                    String webappPath = getServletContext().getRealPath("");
                    videoFileName = UploadUtils.saveVideoFile(videoPart, webappPath);
                }

                int categoryId = (categoryIdParam != null) ? Integer.parseInt(categoryIdParam) : 0;
                int userId = (userIdParam != null) ? Integer.parseInt(userIdParam) : video.getUser().getUserId();
                boolean active = activeParam != null && activeParam.equals("on");

                Category category = null;
                if (categoryId > 0) {
                    category = categoryService.findById(categoryId);
                }

                User user = userService.findById(userId);

                video.setTitle(title);
                video.setDescription(description != null ? description : "");
                video.setPoster(posterFileName != null ? posterFileName : "");
                video.setVideoUrl(videoFileName != null ? videoFileName : "");
                video.setCategory(category);
                video.setUser(user);
                video.setActive(active);
                
                videoService.update(video);
            }

            resp.sendRedirect(req.getContextPath() + "/admin/video/list");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("message", "Lỗi khi cập nhật video: " + e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-edit.jsp");
            dispatcher.forward(req, resp);
        }
    }
}
