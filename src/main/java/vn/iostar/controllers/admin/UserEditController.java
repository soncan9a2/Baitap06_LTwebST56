package vn.iostar.controllers.admin;

import java.io.IOException;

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

@WebServlet(urlPatterns = { "/admin/user/edit" })
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class UserEditController extends HttpServlet {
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
        
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            User user = userService.findById(id);
            
            if (user == null) {
                req.setAttribute("message", "Không tìm thấy user!");
                resp.sendRedirect(req.getContextPath() + "/admin/user/list");
                return;
            }
            
            req.setAttribute("user", user);
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-edit.jsp");
            dispatcher.forward(req, resp);
            
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/user/list");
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
            int id = Integer.parseInt(req.getParameter("userid"));
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String fullname = req.getParameter("fullname");
            String email = req.getParameter("email");
            String phone = req.getParameter("phone");
            String roleidParam = req.getParameter("roleid");
            String activeParam = req.getParameter("active");

            if (username == null || username.trim().isEmpty()) {
                User user = userService.findById(id);
                req.setAttribute("user", user);
                req.setAttribute("message", "Username không được để trống!");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-edit.jsp");
                dispatcher.forward(req, resp);
                return;
            }

            User user = userService.findById(id);
            if (user != null) {
                // Check if username exists for other users
                if (!user.getUsername().equals(username) && userService.checkExistUsername(username)) {
                    req.setAttribute("user", user);
                    req.setAttribute("message", "Username already exists!");
                    RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-edit.jsp");
                    dispatcher.forward(req, resp);
                    return;
                }

                // Check if email exists for other users
                if (email != null && !email.trim().isEmpty() && 
                    !email.equals(user.getEmail()) && userService.checkExistEmail(email)) {
                    req.setAttribute("user", user);
                    req.setAttribute("message", "Email already exists!");
                    RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-edit.jsp");
                    dispatcher.forward(req, resp);
                    return;
                }

                String avatarFileName = user.getAvatar();
                Part avatarPart = req.getPart("avatarFile");
                
                if (avatarPart != null && avatarPart.getSize() > 0) {
                    if (!UploadUtils.isValidImage(avatarPart)) {
                        req.setAttribute("user", user);
                        req.setAttribute("message", "Please select a valid image file for avatar (JPG, PNG, GIF, WEBP)!");
                        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-edit.jsp");
                        dispatcher.forward(req, resp);
                        return;
                    }
                    
                    if (avatarFileName != null && !avatarFileName.isEmpty()) {
                        String webappPath = getServletContext().getRealPath("");
                        UploadUtils.deleteFile(avatarFileName, webappPath + "/uploads/users");
                    }
                    
                    String webappPath = getServletContext().getRealPath("");
                    avatarFileName = UploadUtils.saveUserFile(avatarPart, webappPath);
                }

                user.setUsername(username);
                if (password != null && !password.trim().isEmpty()) {
                    user.setPassword(password);
                }
                user.setFullname(fullname != null ? fullname : "");
                user.setEmail(email != null ? email : "");
                user.setPhone(phone != null ? phone : "");
                user.setAvatar(avatarFileName != null ? avatarFileName : "");
                
                if (roleidParam != null) {
                    user.setRoleid(Integer.parseInt(roleidParam));
                }
                
                boolean active = activeParam != null && activeParam.equals("on");
                user.setActive(active);
                
                userService.update(user);
            }

            resp.sendRedirect(req.getContextPath() + "/admin/user/list");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("message", "Lỗi khi cập nhật user: " + e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/user-edit.jsp");
            dispatcher.forward(req, resp);
        }
    }
}
