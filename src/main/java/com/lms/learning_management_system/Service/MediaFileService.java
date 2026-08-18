package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.MediaFile;

import java.util.List;

public interface MediaFileService {

    MediaFile uploadFile(Long lessonId, String fileName, String fileType, String fileUrl);

    List<MediaFile> getFilesByLesson(Long lessonId);

    void deleteFile(Long id);

}