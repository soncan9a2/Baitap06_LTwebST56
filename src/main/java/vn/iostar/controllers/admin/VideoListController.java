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
import vn.iostar.entity.Video;
import vn.iostar.services.VideoService;
import vn.iostar.services.impl.VideoServiceImpl;
import vn.iostar.utils.Constant;

@WebServlet(urlPatterns = { "/admin/video/list" })
public class VideoListController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    VideoService videoService = new VideoServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || user.getRoleid() != Constant.ROLE_ADMIN) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        String search = req.getParameter("search");
        List<Video> videoList;
        
        if (search != null && !search.trim().isEmpty()) {
            videoList = videoService.findByTitle(search);
            req.setAttribute("search", search);
        } else {
            videoList = videoService.findAll();
        }
        
        req.setAttribute("videoList", videoList);
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/video-list.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        doGet(req, resp);
    }
}
