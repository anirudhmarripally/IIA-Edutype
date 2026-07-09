package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseProgram;
import com.IIA.Models.CourseWhoToAttend;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.CourseWhoToAttendRepository;

@Service
public class CourseWhoToAttendService {

	@Autowired
	private CourseWhoToAttendRepository attendRepository;
	
	@Autowired 
	private CourseProgramRepository programRepository;
	public CourseWhoToAttend addData(Long courseId, CourseWhoToAttend attend) {
		CourseProgram program = programRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("course not found"));
		attend.setCourseProgram(program);
		return attendRepository.save(attend);
	}
	public CourseWhoToAttend getAttend(Long id) {
		return attendRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
	}
	public List<CourseWhoToAttend> getByCourse(Long courseId) {
		return attendRepository.findByCourseProgramId(courseId);
	}
	public List<CourseWhoToAttend> getAllAttend() {
		return attendRepository.findAll();
	}
	public CourseWhoToAttend editAttend(Long id, CourseWhoToAttend attend) {
		CourseWhoToAttend toAttend = attendRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		if(attend.getTittle()!=null) {
			toAttend.setTittle(attend.getTittle());
		}
		if(attend.getDescription()!=null) {
			toAttend.setDescription(attend.getDescription());
		}
		return attendRepository.save(toAttend);
	}
	public void deleteAttend(Long id) {
		CourseWhoToAttend attend = attendRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		attendRepository.delete(attend);
	}

}
