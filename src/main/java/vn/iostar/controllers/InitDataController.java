package vn.iostar.controllers;

import java.io.IOException;
import java.sql.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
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

@WebServlet(urlPatterns = { "/init-data" })
public class InitDataController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        resp.setContentType("text/html; charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        
        resp.getWriter().println("<html><head><meta charset='UTF-8'>");
        resp.getWriter().println("<title>Khởi tạo dữ liệu</title>");
        resp.getWriter().println("<style>body{font-family:Arial;margin:40px;} .success{color:green;} .error{color:red;} .info{color:blue;}</style>");
        resp.getWriter().println("</head><body>");
        resp.getWriter().println("<h2>🚀 Khởi tạo dữ liệu hệ thống</h2>");
        
        try {
            // Test JPA Connection first
            resp.getWriter().println("<p class='info'>📡 Đang kiểm tra kết nối database...</p>");
            
            UserService userService = new UserServiceImpl();
            CategoryService categoryService = new CategoryServiceImpl();
            VideoService videoService = new VideoServiceImpl();
            
            resp.getWriter().println("<p class='success'>✅ Kết nối database thành công!</p>");
            resp.getWriter().println("<p class='info'>📊 Đang kiểm tra và tạo dữ liệu...</p>");
            
            // Check and create admin user
            boolean adminExists = userService.checkExistUsername("admin");
            if (!adminExists) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword("admin123");
                admin.setFullname("Administrator");
                admin.setEmail("admin@example.com");
                admin.setPhone("0123456789");
                admin.setRoleid(Constant.ROLE_ADMIN);
                admin.setActive(true);
                admin.setCreatedDate(new Date(System.currentTimeMillis()));
                userService.insert(admin);
                resp.getWriter().println("<p class='success'>✅ Đã tạo tài khoản admin</p>");
            } else {
                resp.getWriter().println("<p class='info'>ℹ️ Tài khoản admin đã tồn tại</p>");
            }
            
            // Check and create categories
            int categoryCount = categoryService.count();
            if (categoryCount == 0) {
                Category cat1 = new Category("Technology", "fa-laptop", true);
                Category cat2 = new Category("Education", "fa-graduation-cap", true);
                Category cat3 = new Category("Entertainment", "fa-film", true);
                
                categoryService.insert(cat1);
                categoryService.insert(cat2);
                categoryService.insert(cat3);
                resp.getWriter().println("<p class='success'>✅ Đã tạo 3 danh mục mẫu</p>");
            } else {
                resp.getWriter().println("<p class='info'>ℹ️ Đã có " + categoryCount + " danh mục trong hệ thống</p>");
            }
            
            // Check and create videos
            int videoCount = videoService.count();
            if (videoCount == 0) {
                // Get admin user and first category
                User admin = userService.findByUsername("admin").get(0);
                Category tech = categoryService.findByCategoryname("Technology").get(0);
                
                Video video1 = new Video();
                video1.setTitle("Introduction to Java Programming");
                video1.setDescription("Learn the basics of Java programming language");
                video1.setPoster("https://via.placeholder.com/300x200?text=Java");
                video1.setCategory(tech);
                video1.setUser(admin);
                video1.setActive(true);
                video1.setCreatedDate(new Date(System.currentTimeMillis()));
                
                Video video2 = new Video();
                video2.setTitle("Web Development with Spring Boot");
                video2.setDescription("Build modern web applications with Spring Boot framework");
                video2.setPoster("https://via.placeholder.com/300x200?text=Spring");
                video2.setCategory(tech);
                video2.setUser(admin);
                video2.setActive(true);
                video2.setCreatedDate(new Date(System.currentTimeMillis()));
                
                videoService.insert(video1);
                videoService.insert(video2);
                resp.getWriter().println("<p class='success'>✅ Đã tạo 2 video mẫu</p>");
            } else {
                resp.getWriter().println("<p class='info'>ℹ️ Đã có " + videoCount + " video trong hệ thống</p>");
            }
            
            // Final statistics
            int totalUsers = userService.count();
            int totalCategories = categoryService.count();
            int totalVideos = videoService.count();
            
            resp.getWriter().println("<hr>");
            resp.getWriter().println("<h3>📈 Thống kê hệ thống:</h3>");
            resp.getWriter().println("<ul>");
            resp.getWriter().println("<li><strong>Users:</strong> " + totalUsers + "</li>");
            resp.getWriter().println("<li><strong>Categories:</strong> " + totalCategories + "</li>");
            resp.getWriter().println("<li><strong>Videos:</strong> " + totalVideos + "</li>");
            resp.getWriter().println("</ul>");
            
            resp.getWriter().println("<hr>");
            resp.getWriter().println("<h3>🔑 Thông tin đăng nhập:</h3>");
            resp.getWriter().println("<div style='background:#f0f8ff;padding:15px;border-radius:5px;'>");
            resp.getWriter().println("<p><strong>Username:</strong> admin</p>");
            resp.getWriter().println("<p><strong>Password:</strong> admin123</p>");
            resp.getWriter().println("<p><strong>Role:</strong> Administrator</p>");
            resp.getWriter().println("</div>");
            
            resp.getWriter().println("<hr>");
            resp.getWriter().println("<h3>🔗 Điều hướng:</h3>");
            resp.getWriter().println("<p><a href='" + req.getContextPath() + "/login' style='background:#007bff;color:white;padding:10px 20px;text-decoration:none;border-radius:5px;'>🔐 Đăng nhập</a></p>");
            resp.getWriter().println("<p><a href='" + req.getContextPath() + "/' style='background:#28a745;color:white;padding:10px 20px;text-decoration:none;border-radius:5px;'>🏠 Trang chủ</a></p>");
            
        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("<h3 class='error'>❌ Lỗi khi khởi tạo dữ liệu!</h3>");
            resp.getWriter().println("<div style='background:#ffebee;padding:15px;border-radius:5px;color:#c62828;'>");
            resp.getWriter().println("<p><strong>Lỗi:</strong> " + e.getMessage() + "</p>");
            resp.getWriter().println("<p><strong>Nguyên nhân có thể:</strong></p>");
            resp.getWriter().println("<ul>");
            resp.getWriter().println("<li>Database chưa được tạo (JPAST56_Test)</li>");
            resp.getWriter().println("<li>SQL Server chưa chạy hoặc không kết nối được</li>");
            resp.getWriter().println("<li>Thông tin đăng nhập database không đúng</li>");
            resp.getWriter().println("</ul>");
            resp.getWriter().println("</div>");
            resp.getWriter().println("<p><a href='" + req.getContextPath() + "/'>← Về trang chủ</a></p>");
        }
        
        resp.getWriter().println("</body></html>");
    }
}
