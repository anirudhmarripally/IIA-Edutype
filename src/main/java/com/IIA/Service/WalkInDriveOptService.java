package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseProgram;
import com.IIA.Models.WalkInDriveOpt;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.UserRepository;
import com.IIA.Repositories.WalkInDriveOptRepository;

@Service
public class WalkInDriveOptService {

	@Autowired
	private WalkInDriveOptRepository optRepository;
	
	@Autowired
	private CourseProgramRepository programRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	public WalkInDriveOpt optWalk(Long courseId,Long userId, WalkInDriveOpt opt) {
		userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("user not found"));
		
		CourseProgram course = programRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("course not found"));
		opt.setCourseId(courseId);
		opt.setVendorId(course.getVendor().getVendorId());
		opt.setProgramType(course.getVendorCategory().getProgramType());
		
		return optRepository.save(opt);
	}

	public WalkInDriveOpt getOpted(Long id) {
		return optRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
	}

	public List<WalkInDriveOpt> getOptVendor(Long vendorId) {
		return optRepository.findByVendorId(vendorId);
	}

	public List<WalkInDriveOpt> getAllOpted() {
		return optRepository.findAll();
	}

}
