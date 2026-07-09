package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseProgram;
import com.IIA.Models.CourseWhatYouGain;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.CourseWhatYouGainRepository;

@Service
public class WhatYouGainService {
	
	@Autowired
	private CourseWhatYouGainRepository gainRepository;
	
	@Autowired
	private CourseProgramRepository programRepository;

	public CourseWhatYouGain addGainByCourse(Long courseId, CourseWhatYouGain gain) {
		CourseProgram program = programRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("course not found"));
		gain.setCourseProgram(program);
		return gainRepository.save(gain);
	}

	public CourseWhatYouGain getGaining(Long id) {
		return gainRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
	}

	public List<CourseWhatYouGain> getAllGain() {
		return gainRepository.findAll();
	}

	public List<CourseWhatYouGain> getGainByCourse(Long courseId) {
		return gainRepository.findByCourseProgramId(courseId);
	}

	public CourseWhatYouGain editGain(Long id, CourseWhatYouGain gain) {
		CourseWhatYouGain youGain = gainRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
		if(gain.getDescription()!=null) {
			youGain.setDescription(gain.getDescription());
		}
		if(gain.getTittle()!=null) {
			youGain.setTittle(gain.getTittle());
		}
		return gainRepository.save(youGain);
	}

	public void deleteGain(Long id) {
		CourseWhatYouGain gain = gainRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
		gainRepository.delete(gain);
	}

}
