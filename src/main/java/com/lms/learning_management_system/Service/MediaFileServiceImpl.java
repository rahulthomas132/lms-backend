package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Lesson;
import com.lms.learning_management_system.Entity.MediaFile;
import com.lms.learning_management_system.Repository.LessonRepository;
import com.lms.learning_management_system.Repository.MediaFileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MediaFileServiceImpl implements MediaFileService {

    private final MediaFileRepository mediaFileRepository;
    private final LessonRepository lessonRepository;

    public MediaFileServiceImpl(MediaFileRepository mediaFileRepository,
                                LessonRepository lessonRepository) {
        this.mediaFileRepository = mediaFileRepository;
        this.lessonRepository = lessonRepository;
    }

    @Override
    public MediaFile uploadFile(Long lessonId, String fileName, String fileType, String fileUrl) {

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));

        MediaFile mediaFile = new MediaFile();

        mediaFile.setFileName(fileName);
        mediaFile.setFileType(fileType);
        mediaFile.setFileUrl(fileUrl);
        mediaFile.setLesson(lesson);

        return mediaFileRepository.save(mediaFile);
    }

    @Override
    public List<MediaFile> getFilesByLesson(Long lessonId) {
        return mediaFileRepository.findByLessonId(lessonId);
    }

    @Override
    public void deleteFile(Long id) {
        mediaFileRepository.deleteById(id);
    }
}