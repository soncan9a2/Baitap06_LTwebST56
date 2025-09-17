package vn.iostar.utils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import jakarta.servlet.http.Part;

public class UploadUtils {
    
    public static final String UPLOAD_DIRECTORY = "uploads";
    public static final String CATEGORY_UPLOAD_DIR = "uploads/categories";
    public static final String VIDEO_UPLOAD_DIR = "uploads/videos";
    public static final String USER_UPLOAD_DIR = "uploads/users";
    public static String saveFile(Part filePart, String uploadDir) throws IOException {
        if (filePart == null || filePart.getSize() == 0) {
            return null;
        }
        
        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
        String fileExtension = "";
        int lastDotIndex = fileName.lastIndexOf(".");
        if (lastDotIndex > 0) {
            fileExtension = fileName.substring(lastDotIndex);
        }
        
        String uniqueFileName = System.currentTimeMillis() + "_" + fileName;
        
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        Path filePath = uploadPath.resolve(uniqueFileName);
        try (InputStream input = filePart.getInputStream()) {
            Files.copy(input, filePath, StandardCopyOption.REPLACE_EXISTING);
        }
        
        return uniqueFileName;
    }
    
    public static String saveCategoryFile(Part filePart, String webappPath) throws IOException {
        String uploadDir = webappPath + File.separator + CATEGORY_UPLOAD_DIR;
        return saveFile(filePart, uploadDir);
    }
    
    public static String saveVideoFile(Part filePart, String webappPath) throws IOException {
        String uploadDir = webappPath + File.separator + VIDEO_UPLOAD_DIR;
        return saveFile(filePart, uploadDir);
    }
    
    public static String saveUserFile(Part filePart, String webappPath) throws IOException {
        String uploadDir = webappPath + File.separator + USER_UPLOAD_DIR;
        return saveFile(filePart, uploadDir);
    }
    
    public static boolean deleteFile(String fileName, String uploadDir) {
        if (fileName == null || fileName.isEmpty()) {
            return false;
        }
        
        try {
            Path filePath = Paths.get(uploadDir, fileName);
            return Files.deleteIfExists(filePath);
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean isValidImage(Part filePart) {
        if (filePart == null) return false;
        
        String contentType = filePart.getContentType();
        return contentType != null && (
            contentType.equals("image/jpeg") ||
            contentType.equals("image/jpg") ||
            contentType.equals("image/png") ||
            contentType.equals("image/gif") ||
            contentType.equals("image/webp")
        );
    }
    
    public static boolean isValidVideo(Part filePart) {
        if (filePart == null) return false;
        
        String contentType = filePart.getContentType();
        return contentType != null && (
            contentType.equals("video/mp4") ||
            contentType.equals("video/avi") ||
            contentType.equals("video/mov") ||
            contentType.equals("video/wmv") ||
            contentType.equals("video/flv") ||
            contentType.equals("video/webm") ||
            contentType.equals("video/mkv")
        );
    }
    
    public static String getFileUrl(String fileName, String directory, String contextPath) {
        if (fileName == null || fileName.isEmpty()) {
            return null;
        }
        return contextPath + "/" + directory + "/" + fileName;
    }
}
