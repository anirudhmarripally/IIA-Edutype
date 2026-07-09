package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseProgram;
import com.IIA.Models.SoftwareToolsCourse;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.SoftwareToolsCourseRepository;

@Service
public class SoftwareToolsCourseService {
	
	@Autowired
	private SoftwareToolsCourseRepository courseRepository;
	
	@Autowired
	private CourseProgramRepository programRepository;

	public SoftwareToolsCourse addToolByCourse(Long courseId, SoftwareToolsCourse tool) {
		CourseProgram program = programRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("course not found"));
		tool.setCourseProgram(program);
		return courseRepository.save(tool);
	}

	public SoftwareToolsCourse getTool(Long id) {
		return courseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("tool not found"));
	}

	public List<SoftwareToolsCourse> getToolsByCourse(Long courseId) {
		return courseRepository.findByCourseProgramId(courseId);
	}

	public List<SoftwareToolsCourse> getAllTools() {
		return courseRepository.findAll();
	}

	public SoftwareToolsCourse editTool(Long id, SoftwareToolsCourse tool) {
		SoftwareToolsCourse course = courseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("tool not found"));
		if(tool.getSkillImage()!=null) {
			course.setSkillImage(tool.getSkillImage());
		}
		return courseRepository.save(course);
	}

	public void deleteTool(Long id) {
		SoftwareToolsCourse course = courseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("tool not found"));
		courseRepository.delete(course);	
	}

}
