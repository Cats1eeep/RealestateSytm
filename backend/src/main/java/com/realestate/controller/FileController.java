package com.realestate.controller;

import com.realestate.vo.ResultVO;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * 文件上传控制器
 */
@RestController
@RequestMapping("/file")
public class FileController {

    @Value("${app.upload.path:uploads/}")
    private String uploadPath;

    @Value("${app.upload.url-prefix:/api/uploads/}")
    private String urlPrefix;

    // 允许上传的图片类型
    private static final Set<String> ALLOWED_IMAGE_TYPES = new HashSet<>(Arrays.asList(
            "image/jpeg",
            "image/jpg",
            "image/png",
            "image/gif",
            "image/webp"
    ));

    // 允许的文件扩展名
    private static final Set<String> ALLOWED_EXTENSIONS = new HashSet<>(Arrays.asList(
            "jpg", "jpeg", "png", "gif", "webp"
    ));

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB

    /**
     * 初始化上传目录
     */
    @PostConstruct
    public void init() {
        try {
            Path path = Paths.get(uploadPath);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }
        } catch (IOException e) {
            throw new RuntimeException("无法创建上传目录: " + uploadPath, e);
        }
    }

    /**
     * 上传图片
     *
     * @param file 上传的文件
     * @return 图片访问URL
     */
    @PostMapping("/upload")
    public ResultVO<String> upload(@RequestParam("file") MultipartFile file) {
        // 1. 检查文件是否为空
        if (file.isEmpty()) {
            return ResultVO.error("请选择要上传的文件");
        }

        // 2. 检查文件大小
        if (file.getSize() > MAX_FILE_SIZE) {
            return ResultVO.error("文件大小不能超过10MB");
        }

        // 3. 检查文件类型
        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_IMAGE_TYPES.contains(contentType.toLowerCase())) {
            return ResultVO.error("只允许上传图片文件（JPG、PNG、GIF、WebP）");
        }

        // 4. 检查文件扩展名
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.isEmpty()) {
            return ResultVO.error("文件名无效");
        }

        String extension = getFileExtension(originalFilename).toLowerCase();
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            return ResultVO.error("不支持的文件格式");
        }

        try {
            // 5. 生成唯一文件名
            String newFilename = UUID.randomUUID().toString().replace("-", "") + "." + extension;

            // 6. 按日期创建子目录
            String dateDir = java.time.LocalDate.now().toString().replace("-", "");
            Path targetDir = Paths.get(uploadPath, dateDir);
            if (!Files.exists(targetDir)) {
                Files.createDirectories(targetDir);
            }

            // 7. 保存文件
            Path targetPath = targetDir.resolve(newFilename);
            file.transferTo(targetPath.toFile());

            // 8. 返回可访问的URL
            String fileUrl = urlPrefix + dateDir + "/" + newFilename;
            return ResultVO.success(fileUrl);

        } catch (IOException e) {
            return ResultVO.error("文件上传失败: " + e.getMessage());
        }
    }

    /**
     * 获取文件扩展名
     */
    private String getFileExtension(String filename) {
        int lastDotIndex = filename.lastIndexOf('.');
        if (lastDotIndex == -1 || lastDotIndex == filename.length() - 1) {
            return "";
        }
        return filename.substring(lastDotIndex + 1);
    }
}
