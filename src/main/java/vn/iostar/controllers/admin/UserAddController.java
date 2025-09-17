package vn.iostar.controllers.admin;

import java.io.IOException;
import java.sql.Date;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import vn.iostar.entity.User;
import vn.iostar.services.UserService;
import vn.iostar.services.impl.UserServiceImpl;
import vn.iostar.utils.Constant;
import vn.iostar.utils.UploadUtils;

@WebServlet(urlPatterns = { "/admin/user/add" })
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class UserAddController extends HttpServlet {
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
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-add.jsp");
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
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String fullname = req.getParameter("fullname");
            String email = req.getParameter("email");
            String phone = req.getParameter("phone");
            String roleidParam = req.getParameter("roleid");
            String activeParam = req.getParameter("active");

            String avatarFileName = null;
            Part avatarPart = req.getPart("avatarFile");
            
            if (avatarPart != null && avatarPart.getSize() > 0) {
                if (!UploadUtils.isValidImage(avatarPart)) {
                    req.setAttribute("message", "Please select a valid image file for avatar (JPG, PNG, GIF, WEBP)!");
                    RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-add.jsp");
                    dispatcher.forward(req, resp);
                    return;
                }
                
                String webappPath = getServletContext().getRealPath("");
                avatarFileName = UploadUtils.saveUserFile(avatarPart, webappPath);
            }

            // Validation
            if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {
                req.setAttribute("message", "Username và password không được để trống!");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-add.jsp");
                dispatcher.forward(req, resp);
                return;
            }

            // Check if username exists
            if (userService.checkExistUsername(username)) {
                req.setAttribute("message", "Username đã tồn tại!");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-add.jsp");
                dispatcher.forward(req, resp);
                return;
            }

            // Check if email exists
            if (email != null && !email.trim().isEmpty() && userService.checkExistEmail(email)) {
                req.setAttribute("message", "Email đã tồn tại!");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-add.jsp");
                dispatcher.forward(req, resp);
                return;
            }

            int roleid = (roleidParam != null) ? Integer.parseInt(roleidParam) : Constant.ROLE_USER;
            boolean active = activeParam != null && activeParam.equals("on");

            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setFullname(fullname != null ? fullname : "");
            user.setEmail(email != null ? email : "");
            user.setPhone(phone != null ? phone : "");
            user.setAvatar(avatarFileName != null ? avatarFileName : "");
            user.setRoleid(roleid);
            user.setActive(active);
            user.setCreatedDate(new Date(System.currentTimeMillis()));

            userService.insert(user);

            resp.sendRedirect(req.getContextPath() + "/admin/user/list");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("message", "Lỗi khi thêm user: " + e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-add.jsp");
            dispatcher.forward(req, resp);
        }
    }
}
