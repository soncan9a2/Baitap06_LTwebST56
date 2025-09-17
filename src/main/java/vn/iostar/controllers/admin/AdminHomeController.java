package vn.iostar.controllers.admin;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iostar.entity.User;
import vn.iostar.utils.Constant;

@WebServlet(urlPatterns = { "/admin/home" })
public class AdminHomeController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || user.getRoleid() != Constant.ROLE_ADMIN) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        try {
            // Get statistics with try-catch for debugging
            int totalCategories = 0;
            int totalUsers = 0;
            int totalVideos = 0;
            
            // Try to get services
            try {
                vn.iostar.services.CategoryService cateService = new vn.iostar.services.impl.CategoryServiceImpl();
                totalCategories = cateService.count();
            } catch (Exception e) {
                System.out.println("Error getting categories: " + e.getMessage());
                e.printStackTrace();
            }
            
            try {
                vn.iostar.services.UserService userService = new vn.iostar.services.impl.UserServiceImpl();
                totalUsers = userService.count();
            } catch (Exception e) {
                System.out.println("Error getting users: " + e.getMessage());
                e.printStackTrace();
            }
            
            try {
                vn.iostar.services.VideoService videoService = new vn.iostar.services.impl.VideoServiceImpl();
                totalVideos = videoService.count();
            } catch (Exception e) {
                System.out.println("Error getting videos: " + e.getMessage());
                e.printStackTrace();
            }
            
            req.setAttribute("totalCategories", totalCategories);
            req.setAttribute("totalUsers", totalUsers);
            req.setAttribute("totalVideos", totalVideos);
            
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/home.jsp");
            dispatcher.forward(req, resp);
            
        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Error: " + e.getMessage());
        }
    }
}
