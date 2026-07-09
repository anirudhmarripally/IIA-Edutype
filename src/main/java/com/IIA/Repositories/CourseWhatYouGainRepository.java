package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.CourseWhatYouGain;

public interface CourseWhatYouGainRepository extends JpaRepository<CourseWhatYouGain, Long>{

	List<CourseWhatYouGain> findByCourseProgramId(Long courseId);

}
