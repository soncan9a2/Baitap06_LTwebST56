package vn.iostar.controllers.admin;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = { "/admin/simple" })
public class AdminSimpleController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        // Set default statistics
        req.setAttribute("totalCategories", 0);
        req.setAttribute("totalUsers", 0);
        req.setAttribute("totalVideos", 0);
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/home.jsp");
        dispatcher.forward(req, resp);
    }
}
