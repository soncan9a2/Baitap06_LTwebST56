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
import vn.iostar.entity.Category;
import vn.iostar.entity.User;
import vn.iostar.services.CategoryService;
import vn.iostar.services.impl.CategoryServiceImpl;
import vn.iostar.utils.Constant;
import vn.iostar.utils.UploadUtils;

@WebServlet(urlPatterns = { "/admin/category/add" })
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class CategoryAddController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || user.getRoleid() != Constant.ROLE_ADMIN) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/category-add.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || user.getRoleid() != Constant.ROLE_ADMIN) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        try {
            String catename = req.getParameter("catename");
            String statusParam = req.getParameter("status");
            boolean status = statusParam != null && statusParam.equals("on");

            if (catename == null || catename.trim().isEmpty()) {
                req.setAttribute("message", "Category name is required!");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/category-add.jsp");
                dispatcher.forward(req, resp);
                return;
            }

            String iconFileName = null;
            Part iconPart = req.getPart("iconFile");
            
            if (iconPart != null && iconPart.getSize() > 0) {
                if (!UploadUtils.isValidImage(iconPart)) {
                    req.setAttribute("message", "Please select a valid image file (JPG, PNG, GIF, WEBP)!");
                    RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/category-add.jsp");
                    dispatcher.forward(req, resp);
                    return;
                }
                
                String webappPath = getServletContext().getRealPath("");
                iconFileName = UploadUtils.saveCategoryFile(iconPart, webappPath);
            }

            Category category = new Category();
            category.setCateName(catename);
            category.setIcons(iconFileName != null ? iconFileName : "");
            category.setStatus(status);

            cateService.insert(category);

            resp.sendRedirect(req.getContextPath() + "/admin/category/list");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("message", "Error adding category: " + e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/category-add.jsp");
            dispatcher.forward(req, resp);
        }
    }
}
