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

@WebServlet(urlPatterns = { "/admin/category/edit" })
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class CategoryEditController extends HttpServlet {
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
        
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Category category = cateService.findById(id);
            
            if (category == null) {
                req.setAttribute("message", "Không tìm thấy danh mục!");
                resp.sendRedirect(req.getContextPath() + "/admin/category/list");
                return;
            }
            
            req.setAttribute("category", category);
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/category-edit.jsp");
            dispatcher.forward(req, resp);
            
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/category/list");
        }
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
            int id = Integer.parseInt(req.getParameter("cateid"));
            String catename = req.getParameter("catename");
            String statusParam = req.getParameter("status");
            boolean status = statusParam != null && statusParam.equals("on");

            if (catename == null || catename.trim().isEmpty()) {
                Category category = cateService.findById(id);
                req.setAttribute("category", category);
                req.setAttribute("message", "Category name is required!");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/category-edit.jsp");
                dispatcher.forward(req, resp);
                return;
            }

            Category category = cateService.findById(id);
            if (category != null) {
                String iconFileName = category.getIcons();
                Part iconPart = req.getPart("iconFile");
                
                if (iconPart != null && iconPart.getSize() > 0) {
                    if (!UploadUtils.isValidImage(iconPart)) {
                        req.setAttribute("category", category);
                        req.setAttribute("message", "Please select a valid image file (JPG, PNG, GIF, WEBP)!");
                        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/category-edit.jsp");
                        dispatcher.forward(req, resp);
                        return;
                    }
                    
                    if (iconFileName != null && !iconFileName.isEmpty()) {
                        String webappPath = getServletContext().getRealPath("");
                        UploadUtils.deleteFile(iconFileName, webappPath + "/uploads/categories");
                    }
                    
                    String webappPath = getServletContext().getRealPath("");
                    iconFileName = UploadUtils.saveCategoryFile(iconPart, webappPath);
                }

                category.setCateName(catename);
                category.setIcons(iconFileName != null ? iconFileName : "");
                category.setStatus(status);
                
                cateService.update(category);
            }

            resp.sendRedirect(req.getContextPath() + "/admin/category/list");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("message", "Lỗi khi cập nhật danh mục: " + e.getMessage());
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/category-edit.jsp");
            dispatcher.forward(req, resp);
        }
    }
}
