package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseProgram;
import com.IIA.Models.CourseWhyToAttend;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.CourseWhyToAttendRepository;

@Service
public class CourseWhyToAttendService {

	@Autowired
	private CourseWhyToAttendRepository attendRepository;

	@Autowired
	private CourseProgramRepository programRepository;

	public CourseWhyToAttend addByCourse(Long courseId, CourseWhyToAttend attend) {
		CourseProgram program = programRepository.findById(courseId)
				.orElseThrow(() -> new ResourceNotFoundException("course not found"));
		attend.setCourseProgram(program);
		return attendRepository.save(attend);
	}

	public CourseWhyToAttend getAttend(Long id) {
		return attendRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
	}

	public List<CourseWhyToAttend> getAllAttend() {
		return attendRepository.findAll();
	}

	public List<CourseWhyToAttend> getAttendByCourse(Long courseId) {
		return attendRepository.findByCourseProgramId(courseId);
	}

	public CourseWhyToAttend editAttend(Long id, CourseWhyToAttend attend) {
		CourseWhyToAttend toAttend = attendRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("not found"));
		if (attend.getDescription() != null) {
			toAttend.setDescription(attend.getDescription());
		}
		if (attend.getTittle() != null) {
			toAttend.setTittle(attend.getTittle());
		}
		return attendRepository.save(toAttend);
	}

	public void deleteAttend(Long id) {
		CourseWhyToAttend attend = attendRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("not found"));
		attendRepository.delete(attend);
	}

}
