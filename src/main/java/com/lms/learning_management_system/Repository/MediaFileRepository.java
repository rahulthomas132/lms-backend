package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.MediaFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MediaFileRepository extends JpaRepository<MediaFile, Long> {

    List<MediaFile> findByLessonId(Long lessonId);

}