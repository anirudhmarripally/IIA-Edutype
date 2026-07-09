package com.IIA.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseCurriculum;
import com.IIA.Models.CourseProgram;
import com.IIA.Models.SubCurriculum;
import com.IIA.Repositories.CourseCurriculumRepository;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.SubCurriculumRepository;

@Service
public class CourseCurriculumService {

	@Autowired
	private CourseCurriculumRepository curriculumRepository;

	@Autowired
	private CourseProgramRepository programRepository;

	@Autowired
	private SubCurriculumRepository subCurriculumRepository;

	public CourseCurriculum addCurriculumWithSubtopics(Long courseId, CourseCurriculum curriculum) {
		CourseProgram program = programRepository.findById(courseId)
				.orElseThrow(() -> new ResourceNotFoundException("Course not found"));

		curriculum.setCourseProgram(program); // Set course reference

		// Set back-reference in subcurriculum
		if (curriculum.getSubCurriculum() != null) {
			for (SubCurriculum sub : curriculum.getSubCurriculum()) {
				sub.setCourseCurriculum(curriculum);
			}
		}

		return curriculumRepository.save(curriculum);
	}

	public List<CourseCurriculum> getBycourseId(Long courseId) {
		return curriculumRepository.findByCourseProgramId(courseId);
	}

	public CourseCurriculum getCurriculum(Long id) {
		return curriculumRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("curriculum not found"));
	}

	public List<CourseCurriculum> getAllCurriculum() {
		return curriculumRepository.findAll();
	}

	public CourseCurriculum updateCurriculum(Long curriculumId, CourseCurriculum updatedCurriculum) {
		CourseCurriculum existing = curriculumRepository.findById(curriculumId)
				.orElseThrow(() -> new ResourceNotFoundException("Curriculum not found with ID: " + curriculumId));

		// Update fields
		existing.setTittle(updatedCurriculum.getTittle());

		// Clear existing subcurriculum if needed
		existing.getSubCurriculum().clear();

		for (SubCurriculum sub : updatedCurriculum.getSubCurriculum()) {
			sub.setCourseCurriculum(existing); // Set back-reference
			existing.getSubCurriculum().add(sub);
		}

		return curriculumRepository.save(existing);
	}

	public void deleteCurriculum(Long id) {
		CourseCurriculum curriculum = curriculumRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("curriculum not found"));
		curriculumRepository.delete(curriculum);
	}

	public SubCurriculum getSubCurriculum(Long id) {
		return subCurriculumRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
	}

	public List<SubCurriculum> getAllSubCurriculum() {
		return subCurriculumRepository.findAll();
	}

	public SubCurriculum editSubCurriculum(Long id, SubCurriculum subCurriculum) {
		SubCurriculum curriculum = subCurriculumRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
		if(subCurriculum.getDescription()!=null) {
			curriculum.setDescription(subCurriculum.getDescription());
		}
		if(subCurriculum.getSubTittle()!=null) {
			curriculum.setSubTittle(curriculum.getSubTittle());
		}
		return subCurriculumRepository.save(curriculum);
	}

	public void deleteSubCurriculum(Long id) {
		SubCurriculum curriculum = subCurriculumRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
		subCurriculumRepository.delete(curriculum);
	}

}
