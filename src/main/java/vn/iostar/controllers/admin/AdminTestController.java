package vn.iostar.controllers.admin;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = { "/admin/test" })
public class AdminTestController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        resp.setContentType("text/html; charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        
        try {
            resp.getWriter().println("<html><head><meta charset='UTF-8'></head><body>");
            resp.getWriter().println("<h2>Admin Test Controller</h2>");
            
            // Test basic functionality
            resp.getWriter().println("<p>Admin controller is working!</p>");
            
            // Test class loading
            try {
                Class.forName("vn.iostar.entity.User");
                resp.getWriter().println("<p>✓ User entity loaded successfully</p>");
            } catch (ClassNotFoundException e) {
                resp.getWriter().println("<p>✗ User entity not found: " + e.getMessage() + "</p>");
            }
            
            try {
                Class.forName("vn.iostar.dao.CategoryDao");
                resp.getWriter().println("<p>✓ CategoryDao loaded successfully</p>");
            } catch (ClassNotFoundException e) {
                resp.getWriter().println("<p>✗ CategoryDao not found: " + e.getMessage() + "</p>");
            }
            
            try {
                Class.forName("vn.iostar.dao.impl.CategoryDaoImpl");
                resp.getWriter().println("<p>✓ CategoryDaoImpl loaded successfully</p>");
            } catch (ClassNotFoundException e) {
                resp.getWriter().println("<p>✗ CategoryDaoImpl not found: " + e.getMessage() + "</p>");
            }
            
            try {
                Class.forName("vn.iostar.services.CategoryService");
                resp.getWriter().println("<p>✓ CategoryService loaded successfully</p>");
            } catch (ClassNotFoundException e) {
                resp.getWriter().println("<p>✗ CategoryService not found: " + e.getMessage() + "</p>");
            }
            
            try {
                Class.forName("vn.iostar.services.impl.CategoryServiceImpl");
                resp.getWriter().println("<p>✓ CategoryServiceImpl loaded successfully</p>");
            } catch (ClassNotFoundException e) {
                resp.getWriter().println("<p>✗ CategoryServiceImpl not found: " + e.getMessage() + "</p>");
            }
            
            // Test JPA Config
            try {
                Class.forName("vn.iostar.configs.JPAConfig");
                resp.getWriter().println("<p>✓ JPAConfig loaded successfully</p>");
                
                // Try to get EntityManager
                vn.iostar.configs.JPAConfig.getEntityManager();
                resp.getWriter().println("<p>✓ EntityManager created successfully</p>");
            } catch (Exception e) {
                resp.getWriter().println("<p>✗ JPA/Database error: " + e.getMessage() + "</p>");
                e.printStackTrace();
            }
            
            resp.getWriter().println("<p><a href='" + req.getContextPath() + "/admin/home'>Go to Admin Home</a></p>");
            resp.getWriter().println("<p><a href='" + req.getContextPath() + "/'>Go to Main Page</a></p>");
            resp.getWriter().println("</body></html>");
            
        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("<html><head><meta charset='UTF-8'></head><body>");
            resp.getWriter().println("<h2>Error in Test Controller</h2>");
            resp.getWriter().println("<p>Error: " + e.getMessage() + "</p>");
            resp.getWriter().println("</body></html>");
        }
    }
}
