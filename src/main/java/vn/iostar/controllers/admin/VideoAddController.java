package vn.iostar.controllers.admin;

import java.io.IOException;
import java.sql.Date;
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

@WebServlet(urlPatterns = { "/admin/video/add" })
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 500,      // 500MB for video files
    maxRequestSize = 1024 * 1024 * 600    // 600MB
)
public class VideoAddController extends HttpServlet {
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
        
        // Load categories and users for dropdowns
        List<Category> categories = categoryService.findAll();
        List<User> users = userService.findAll();
        
        req.setAttribute("categories", categories);
        req.setAttribute("users", users);
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-add.jsp");
        dispatcher.forward(req, resp);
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
            String title = req.getParameter("title");
            String description = req.getParameter("description");
            String categoryIdParam = req.getParameter("categoryId");
            String userIdParam = req.getParameter("userId");
            String activeParam = req.getParameter("active");

            // Validation
            if (title == null || title.trim().isEmpty()) {
                List<Category> categories = categoryService.findAll();
                List<User> users = userService.findAll();
                req.setAttribute("categories", categories);
                req.setAttribute("users", users);
                req.setAttribute("message", "Title is required!");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-add.jsp");
                dispatcher.forward(req, resp);
                return;
            }

            String posterFileName = null;
            Part posterPart = req.getPart("posterFile");
            
            if (posterPart != null && posterPart.getSize() > 0) {
                if (!UploadUtils.isValidImage(posterPart)) {
                    List<Category> categories = categoryService.findAll();
                    List<User> users = userService.findAll();
                    req.setAttribute("categories", categories);
                    req.setAttribute("users", users);
                    req.setAttribute("message", "Please select a valid image file for poster (JPG, PNG, GIF, WEBP)!");
                    RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-add.jsp");
                    dispatcher.forward(req, resp);
                    return;
                }
                
                String webappPath = getServletContext().getRealPath("");
                posterFileName = UploadUtils.saveVideoFile(posterPart, webappPath);
            }

            String videoFileName = null;
            Part videoPart = req.getPart("videoFile");
            
            if (videoPart != null && videoPart.getSize() > 0) {
                if (!UploadUtils.isValidVideo(videoPart)) {
                    List<Category> categories = categoryService.findAll();
                    List<User> users = userService.findAll();
                    req.setAttribute("categories", categories);
                    req.setAttribute("users", users);
                    req.setAttribute("message", "Please select a valid video file (MP4, AVI, MOV, WMV, FLV, WEBM, MKV)!");
                    RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-add.jsp");
                    dispatcher.forward(req, resp);
                    return;
                }
                
                String webappPath = getServletContext().getRealPath("");
                videoFileName = UploadUtils.saveVideoFile(videoPart, webappPath);
            }

            int categoryId = (categoryIdParam != null) ? Integer.parseInt(categoryIdParam) : 0;
            int userId = (userIdParam != null) ? Integer.parseInt(userIdParam) : currentUser.getUserId();
            boolean active = activeParam != null && activeParam.equals("on");

            Category category = null;
            if (categoryId > 0) {
                category = categoryService.findById(categoryId);
            }

            User user = userService.findById(userId);

            Video video = new Video();
            video.setTitle(title);
            video.setDescription(description != null ? description : "");
            video.setPoster(posterFileName != null ? posterFileName : "");
            video.setVideoUrl(videoFileName != null ? videoFileName : "");
            video.setCategory(category);
            video.setUser(user);
            video.setActive(active);
            video.setCreatedDate(new Date(System.currentTimeMillis()));

            videoService.insert(video);

            resp.sendRedirect(req.getContextPath() + "/admin/video/list");

        } catch (Exception e) {
            e.printStackTrace();
            List<Category> categories = categoryService.findAll();
            List<User> users = userService.findAll();
            req.setAttribute("categories", categories);
            req.setAttribute("users", users);
            req.setAttribute("message", "Error adding video: " + e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-add.jsp");
            dispatcher.forward(req, resp);
        }
    }
}
