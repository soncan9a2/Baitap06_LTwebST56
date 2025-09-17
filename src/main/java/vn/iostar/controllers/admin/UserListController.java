package vn.iostar.controllers.admin;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iostar.entity.User;
import vn.iostar.services.UserService;
import vn.iostar.services.impl.UserServiceImpl;
import vn.iostar.utils.Constant;

@WebServlet(urlPatterns = { "/admin/user/list" })
public class UserListController extends HttpServlet {
    private static final long serialVersionUID = 1L;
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
        
        String search = req.getParameter("search");
        List<User> userList;
        
        if (search != null && !search.trim().isEmpty()) {
            userList = userService.findByUsername(search);
            req.setAttribute("search", search);
        } else {
            userList = userService.findAll();
        }
        
        req.setAttribute("userList", userList);
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-list.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        doGet(req, resp);
    }
}
