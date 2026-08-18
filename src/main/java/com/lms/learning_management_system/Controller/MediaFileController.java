package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.MediaFile;
import com.lms.learning_management_system.Service.MediaFileService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;

import java.util.List;

@RestController
@RequestMapping("/media")
public class MediaFileController {

    private final MediaFileService mediaFileService;

    public MediaFileController(MediaFileService mediaFileService) {
        this.mediaFileService = mediaFileService;
    }

    @PostMapping("/upload/{lessonId}")
    public MediaFile uploadFile(@PathVariable Long lessonId,
                                @RequestParam("file") MultipartFile file) throws IOException {

        String uploadDir = "E:/Chrome/Java Projects/learning-management-system/learning-management-system/uploads/";

        File directory = new File(uploadDir);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        String fileName = file.getOriginalFilename();

        File destination = new File(directory, fileName);

        file.transferTo(destination);

        return mediaFileService.uploadFile(
                lessonId,
                fileName,
                file.getContentType(),
                destination.getAbsolutePath()
        );
    }

    @GetMapping("/lesson/{lessonId}")
    public List<MediaFile> getFilesByLesson(@PathVariable Long lessonId) {

        return mediaFileService.getFilesByLesson(lessonId);
    }

    @DeleteMapping("/{id}")
    public String deleteFile(@PathVariable Long id) {

        mediaFileService.deleteFile(id);

        return "Media File Deleted Successfully";
    }
}