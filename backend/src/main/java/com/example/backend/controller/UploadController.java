package com.example.backend.controller;

import com.example.backend.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 文件上传控制器
 */
@Tag(name = "文件上传")
@RestController
@RequestMapping("/api/upload")
public class UploadController {

    private static final Logger logger = LoggerFactory.getLogger(UploadController.class);

    @Value("${upload.path:uploads}")
    private String uploadPath;

    @Value("${upload.url-prefix:/images}")
    private String urlPrefix;

    @Operation(summary = "上传图片")
    @PostMapping("/image")
    public Result<Map<String, String>> uploadImage(
            @RequestParam("file") MultipartFile file,
            HttpServletRequest request) {
        
        if (file.isEmpty()) {
            return Result.error("请选择要上传的文件");
        }

        // 检查文件类型
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            return Result.error("只能上传图片文件");
        }

        // 检查文件大小 (2MB)
        if (file.getSize() > 2 * 1024 * 1024) {
            return Result.error("图片大小不能超过2MB");
        }

        try {
            // 生成文件名
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String fileName = UUID.randomUUID().toString() + extension;

            // 按日期创建目录
            String dateDir = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            String uploadDir = uploadPath + File.separator + "images" + File.separator + dateDir;
            
            // 创建目录
            Path uploadPathObj = Paths.get(uploadDir);
            if (!Files.exists(uploadPathObj)) {
                Files.createDirectories(uploadPathObj);
            }

            // 保存文件
            Path filePath = uploadPathObj.resolve(fileName);
            Files.copy(file.getInputStream(), filePath);

            // 生成访问URL
            String relativePath = urlPrefix + "/" + dateDir + "/" + fileName;
            
            Map<String, String> result = new HashMap<>();
            result.put("url", relativePath);
            result.put("fileName", fileName);
            result.put("originalName", originalFilename);

            logger.info("图片上传成功: {}", relativePath);
            return Result.success(result);

        } catch (IOException e) {
            logger.error("图片上传失败", e);
            return Result.error("上传失败: " + e.getMessage());
        }
    }

    @Operation(summary = "删除图片")
    @DeleteMapping("/image")
    public Result<Void> deleteImage(@RequestParam String url) {
        try {
            // 从URL中提取文件路径
            String relativePath = url.replace(urlPrefix + "/", "");
            String filePath = uploadPath + File.separator + "images" + File.separator + relativePath.replace("/", File.separator);
            
            Path path = Paths.get(filePath);
            if (Files.exists(path)) {
                Files.delete(path);
                logger.info("图片删除成功: {}", url);
                return Result.success();
            } else {
                return Result.error("文件不存在");
            }
        } catch (IOException e) {
            logger.error("图片删除失败", e);
            return Result.error("删除失败: " + e.getMessage());
        }
    }
}

