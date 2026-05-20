package com.lsbs.util;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.util.UUID;

/**
 * Utility class for handling file uploads for images.
 */
public class FileUploadUtil {
    
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5MB
    private static final String[] ALLOWED_EXTENSIONS = {".jpg", ".jpeg", ".png", ".gif", ".webp"};
    
    /**
     * Process and save uploaded image file
     */
    public static String uploadImage(HttpServletRequest request, String partName, String uploadDir) 
            throws ServletException, IOException {
        Logger.info("=== Starting image upload for: " + partName + " in directory: " + uploadDir + " ===");
        
        try {
            Part filePart = null;
            try {
                filePart = request.getPart(partName);
                if (filePart != null) {
                    Logger.info("✓ Got part: " + partName + ", size: " + filePart.getSize() + " bytes");
                } else {
                    Logger.warning("Part " + partName + " is null in request");
                }
            } catch (Exception e) {
                Logger.error("✗ Exception getting part '" + partName + "': " + e.getMessage(), e);
                return null;
            }
            
            if (filePart == null) {
                Logger.debug("File part is null");
                return null;
            }
            
            long fileSize = filePart.getSize();
            Logger.info("✓ File size: " + fileSize + " bytes");
            
            if (fileSize == 0) {
                Logger.debug("Empty file part (size=0)");
                return null;
            }
            
            // Get original filename
            String fileName = getFileName(filePart);
            String contentType = filePart.getContentType();
            Logger.info("✓ Filename: " + fileName + ", Content-Type: " + contentType);
            
            if (fileName == null || fileName.trim().isEmpty()) {
                Logger.error("✗ Invalid filename extracted");
                return null;
            }
            
            // Validate file size
            if (fileSize > MAX_FILE_SIZE) {
                Logger.error("✗ File size exceeds 5MB limit");
                return null;
            }
            
            // Validate file extension
            if (!isValidImageExtension(fileName)) {
                Logger.error("✗ Invalid file extension: " + fileName);
                return null;
            }
            Logger.info("✓ File extension valid");
            
            // Generate unique filename
            String uniqueFileName = generateUniqueFileName(fileName);
            Logger.info("✓ Generated unique filename: " + uniqueFileName);
            
            // Get upload directory path
            String uploadPath = getUploadDirectoryPath(request, uploadDir);
            if (uploadPath == null) {
                Logger.error("✗ Could not determine upload directory path");
                return null;
            }
            Logger.info("✓ Upload path resolved to: " + uploadPath);
            
            File uploadDirectory = new File(uploadPath);
            if (!uploadDirectory.exists()) {
                boolean created = uploadDirectory.mkdirs();
                if (!created) {
                    Logger.error("✗ Failed to create upload directory: " + uploadPath);
                    return null;
                }
                Logger.info("✓ Created upload directory: " + uploadPath);
            } else {
                Logger.info("✓ Upload directory already exists");
            }
            
            // Check directory is writable
            if (!uploadDirectory.canWrite()) {
                Logger.error("✗ Upload directory not writable: " + uploadPath);
                return null;
            }
            Logger.info("✓ Upload directory is writable");
            
            // Save file
            String filePath = uploadPath + File.separator + uniqueFileName;
            Logger.info("→ Saving file to: " + filePath);
            saveFile(filePart, filePath);
            Logger.info("✓ File saved by saveFile method");
            
            // Verify file exists
            File savedFile = new File(filePath);
            if (!savedFile.exists()) {
                Logger.error("✗ File does not exist after save: " + filePath);
                return null;
            }
            
            long savedSize = savedFile.length();
            if (savedSize == 0) {
                Logger.error("✗ File is empty after save: " + filePath);
                return null;
            }
            Logger.info("✓ File verified: " + savedSize + " bytes saved");
            
            String relativePath = uploadDir + "/" + uniqueFileName;
            Logger.info("✓ Upload successful! Relative path: " + relativePath);
            Logger.info("=== Upload process completed successfully ===");
            
            return relativePath;
            
        } catch (Exception e) {
            Logger.error("✗ EXCEPTION in uploadImage: " + e.getClass().getName() + " - " + e.getMessage());
            e.printStackTrace();
            for (StackTraceElement ste : e.getStackTrace()) {
                Logger.error("  at " + ste);
            }
            return null;
        }
    }
    
    /**
     * Determine the upload directory path with multiple fallbacks
     */
    private static String getUploadDirectoryPath(HttpServletRequest request, String uploadDir) {
        String path = null;
        Logger.info("  → Attempting to resolve upload directory...");
        
        // Try method 1: getRealPath on upload directory
        try {
            path = request.getServletContext().getRealPath("/" + uploadDir);
            if (path != null) {
                File f = new File(path);
                if (!f.exists()) {
                    f.mkdirs();
                }
                if (f.exists() && f.canWrite()) {
                    Logger.info("    ✓ Method 1 succeeded: " + path);
                    return path;
                } else {
                    Logger.debug("    Method 1 path not writable/creatable");
                }
            } else {
                Logger.debug("    Method 1 returned null");
            }
        } catch (Exception e) {
            Logger.debug("    Method 1 failed: " + e.getMessage());
        }
        
        // Try method 2: getRealPath on root and append directory
        try {
            String root = request.getServletContext().getRealPath("/");
            if (root != null) {
                path = root + uploadDir.replace("/", File.separator);
                File f = new File(path);
                if (!f.exists()) {
                    f.mkdirs();
                }
                if (f.exists() && f.canWrite()) {
                    Logger.info("    ✓ Method 2 succeeded: " + path);
                    return path;
                } else {
                    Logger.debug("    Method 2 path not writable/creatable");
                }
            } else {
                Logger.debug("    Method 2 root is null");
            }
        } catch (Exception e) {
            Logger.debug("    Method 2 failed: " + e.getMessage());
        }
        
        // Try method 3: Source directory in project
        try {
            String userDir = System.getProperty("user.dir");
            if (userDir != null) {
                path = userDir + File.separator + "src" + File.separator + "main" + File.separator + "webapp" + File.separator + uploadDir.replace("/", File.separator);
                File f = new File(path);
                if (!f.exists()) {
                    f.mkdirs();
                }
                if (f.exists() && f.canWrite()) {
                    Logger.info("    ✓ Method 3 (Source directory) succeeded: " + path);
                    return path;
                } else {
                    Logger.debug("    Method 3 path not writable/creatable");
                }
            }
        } catch (Exception e) {
            Logger.debug("    Method 3 failed: " + e.getMessage());
        }

        // Try method 4: Fallback to local 'uploads' directory
        try {
            String userDir = System.getProperty("user.dir");
            if (userDir != null) {
                path = userDir + File.separator + "uploads" + File.separator + uploadDir.replace("/", File.separator);
                File f = new File(path);
                if (!f.exists()) {
                    f.mkdirs();
                }
                if (f.exists() && f.canWrite()) {
                    Logger.info("    ✓ Method 4 succeeded: " + path);
                    return path;
                }
            }
        } catch (Exception e) {
            Logger.debug("    Method 4 failed: " + e.getMessage());
        }
        
        // Try method 5: Use temp directory
        try {
            String tempDir = System.getProperty("java.io.tmpdir");
            path = tempDir + File.separator + "lsbs_uploads" + File.separator + uploadDir.replace("/", File.separator);
            File f = new File(path);
            if (!f.exists()) {
                f.mkdirs();
            }
            Logger.info("    ✓ Method 5 fallback: " + path);
            return path;
        } catch (Exception e) {
            Logger.debug("    Method 5 failed: " + e.getMessage());
        }
        
        Logger.error("    ✗ All path resolution methods failed!");
        return null;
    }
    
    /**
     * Save file from Part using input stream
     */
    private static void saveFile(Part part, String filePath) throws IOException {
        Logger.debug("    → Starting file write with InputStream...");
        try (InputStream input = part.getInputStream();
             FileOutputStream output = new FileOutputStream(filePath)) {
            
            byte[] buffer = new byte[8192];
            int bytesRead;
            int totalWritten = 0;
            
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
                totalWritten += bytesRead;
            }
            output.flush();
            Logger.debug("    ✓ File write completed: " + totalWritten + " bytes written");
        }
    }
    
    /**
     * Extract filename from Part header
     */
    private static String getFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        if (contentDisposition == null) {
            Logger.debug("content-disposition header is null");
            return null;
        }
        
        for (String token : contentDisposition.split(";")) {
            if (token.trim().startsWith("filename")) {
                String fileName = token.substring(token.indexOf('=') + 1).replaceAll("\"", "").trim();
                
                // Extract just the filename from full paths
                if (fileName.contains("\\")) {
                    fileName = fileName.substring(fileName.lastIndexOf("\\") + 1);
                }
                if (fileName.contains("/")) {
                    fileName = fileName.substring(fileName.lastIndexOf("/") + 1);
                }
                
                return fileName.trim();
            }
        }
        Logger.debug("filename not found in content-disposition");
        return null;
    }
    
    /**
     * Validate file extension
     */
    private static boolean isValidImageExtension(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            return false;
        }
        
        fileName = fileName.toLowerCase();
        for (String ext : ALLOWED_EXTENSIONS) {
            if (fileName.endsWith(ext)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Generate unique filename using UUID
     */
    private static String generateUniqueFileName(String originalFileName) {
        String extension = originalFileName.substring(originalFileName.lastIndexOf('.'));
        return UUID.randomUUID().toString() + extension;
    }
    
    /**
     * Delete a file
     */
    public static boolean deleteFile(String filePath, String uploadDir, HttpServletRequest request) {
        try {
            String realPath = request.getServletContext().getRealPath("/" + filePath);
            File file = new File(realPath);
            if (file.exists()) {
                return file.delete();
            }
        } catch (Exception e) {
            Logger.error("Failed to delete file: " + e.getMessage());
        }
        return false;
    }
}
