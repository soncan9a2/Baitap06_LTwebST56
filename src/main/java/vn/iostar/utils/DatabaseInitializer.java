package vn.iostar.utils;

import java.sql.Date;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import vn.iostar.entity.Category;
import vn.iostar.entity.User;
import vn.iostar.entity.Video;
import vn.iostar.services.CategoryService;
import vn.iostar.services.UserService;
import vn.iostar.services.VideoService;
import vn.iostar.services.impl.CategoryServiceImpl;
import vn.iostar.services.impl.UserServiceImpl;
import vn.iostar.services.impl.VideoServiceImpl;

@WebListener
public class DatabaseInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("🚀 Starting application - Initializing database...");
        
        try {
            UserService userService = new UserServiceImpl();
            CategoryService categoryService = new CategoryServiceImpl();
            VideoService videoService = new VideoServiceImpl();
            
            // Initialize admin user if not exists
            if (!userService.checkExistUsername("admin")) {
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
                System.out.println("✅ Created admin user: admin/admin123");
            } else {
                System.out.println("ℹ️ Admin user already exists");
            }
            
            // Initialize demo users
            if (!userService.checkExistUsername("manager")) {
                User manager = new User();
                manager.setUsername("manager");
                manager.setPassword("manager123");
                manager.setFullname("Manager User");
                manager.setEmail("manager@example.com");
                manager.setPhone("0123456788");
                manager.setRoleid(Constant.ROLE_MANAGER);
                manager.setActive(true);
                manager.setCreatedDate(new Date(System.currentTimeMillis()));
                userService.insert(manager);
                System.out.println("✅ Created manager user: manager/manager123");
            }
            
            if (!userService.checkExistUsername("user")) {
                User user = new User();
                user.setUsername("user");
                user.setPassword("user123");
                user.setFullname("Regular User");
                user.setEmail("user@example.com");
                user.setPhone("0123456787");
                user.setRoleid(Constant.ROLE_USER);
                user.setActive(true);
                user.setCreatedDate(new Date(System.currentTimeMillis()));
                userService.insert(user);
                System.out.println("✅ Created regular user: user/user123");
            }
            
            // Initialize categories if empty
            if (categoryService.count() == 0) {
                Category cat1 = new Category("Technology", "fa-laptop", true);
                Category cat2 = new Category("Education", "fa-graduation-cap", true);
                Category cat3 = new Category("Entertainment", "fa-film", true);
                Category cat4 = new Category("Science", "fa-flask", true);
                Category cat5 = new Category("Sports", "fa-futbol", true);
                
                categoryService.insert(cat1);
                categoryService.insert(cat2);
                categoryService.insert(cat3);
                categoryService.insert(cat4);
                categoryService.insert(cat5);
                System.out.println("✅ Created 5 sample categories");
            } else {
                System.out.println("ℹ️ Categories already exist: " + categoryService.count());
            }
            
            // Initialize videos if empty
            if (videoService.count() == 0) {
                User admin = userService.findByUsername("admin").get(0);
                User manager = userService.findByUsername("manager").get(0);
                
                Category tech = categoryService.findByCategoryname("Technology").get(0);
                Category edu = categoryService.findByCategoryname("Education").get(0);
                Category ent = categoryService.findByCategoryname("Entertainment").get(0);
                
                // Technology videos
                Video video1 = new Video();
                video1.setTitle("Introduction to Java Programming");
                video1.setDescription("Learn the basics of Java programming language with hands-on examples");
                video1.setPoster("https://via.placeholder.com/300x200?text=Java+Programming");
                video1.setVideoUrl("");
                video1.setCategory(tech);
                video1.setUser(admin);
                video1.setActive(true);
                video1.setViews(150);
                video1.setCreatedDate(new Date(System.currentTimeMillis()));
                
                Video video2 = new Video();
                video2.setTitle("Web Development with Spring Boot");
                video2.setDescription("Build modern web applications using Spring Boot framework");
                video2.setPoster("https://via.placeholder.com/300x200?text=Spring+Boot");
                video2.setVideoUrl("");
                video2.setCategory(tech);
                video2.setUser(admin);
                video2.setActive(true);
                video2.setViews(89);
                video2.setCreatedDate(new Date(System.currentTimeMillis()));
                
                Video video3 = new Video();
                video3.setTitle("Database Design with JPA");
                video3.setDescription("Master database design and JPA implementation");
                video3.setPoster("https://via.placeholder.com/300x200?text=JPA+Database");
                video3.setVideoUrl("");
                video3.setCategory(tech);
                video3.setUser(manager);
                video3.setActive(true);
                video3.setViews(203);
                video3.setCreatedDate(new Date(System.currentTimeMillis()));
                
                // Education videos
                Video video4 = new Video();
                video4.setTitle("Software Engineering Principles");
                video4.setDescription("Learn fundamental principles of software engineering");
                video4.setPoster("https://via.placeholder.com/300x200?text=Software+Engineering");
                video4.setCategory(edu);
                video4.setUser(admin);
                video4.setActive(true);
                video4.setViews(67);
                video4.setCreatedDate(new Date(System.currentTimeMillis()));
                
                Video video5 = new Video();
                video5.setTitle("Project Management Basics");
                video5.setDescription("Essential project management skills for developers");
                video5.setPoster("https://via.placeholder.com/300x200?text=Project+Management");
                video5.setCategory(edu);
                video5.setUser(manager);
                video5.setActive(true);
                video5.setViews(112);
                video5.setCreatedDate(new Date(System.currentTimeMillis()));
                
                // Entertainment video
                Video video6 = new Video();
                video6.setTitle("Coding Music & Productivity");
                video6.setDescription("Best music and tips for coding productivity");
                video6.setPoster("https://via.placeholder.com/300x200?text=Coding+Music");
                video6.setCategory(ent);
                video6.setUser(admin);
                video6.setActive(true);
                video6.setViews(345);
                video6.setCreatedDate(new Date(System.currentTimeMillis()));
                
                videoService.insert(video1);
                videoService.insert(video2);
                videoService.insert(video3);
                videoService.insert(video4);
                videoService.insert(video5);
                videoService.insert(video6);
                System.out.println("✅ Created 6 sample videos");
            } else {
                System.out.println("ℹ️ Videos already exist: " + videoService.count());
            }
            
            // Print final statistics
            int totalUsers = userService.count();
            int totalCategories = categoryService.count();
            int totalVideos = videoService.count();
            
            System.out.println("📊 Database initialization completed!");
            System.out.println("   - Users: " + totalUsers);
            System.out.println("   - Categories: " + totalCategories);
            System.out.println("   - Videos: " + totalVideos);
            System.out.println("🔑 Demo accounts:");
            System.out.println("   - Admin: admin/admin123");
            System.out.println("   - Manager: manager/manager123");
            System.out.println("   - User: user/user123");
            
        } catch (Exception e) {
            System.err.println("❌ Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("🛑 Application shutting down...");
    }
}
