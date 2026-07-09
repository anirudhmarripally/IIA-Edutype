package com.IIA.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Models.CourseFeedback;
import com.IIA.Repositories.CourseFeedbackRepository;
import com.IIA.Repositories.CourseRegisterItemrepository;

import jakarta.transaction.Transactional;

@Service
public class CourseFeedbackService {
	
	@Autowired
	private CourseFeedbackRepository courseFeedbackRepository;
	
	@Autowired
	private CourseRegisterItemrepository courseRegisterItemRepository;
	
	@Transactional
	public CourseFeedback addFeedback(Long userId, Long courseId, int rating, String comment) {
	    // Check if the user has actually purchased / registered this course
	    boolean registered = courseRegisterItemRepository.existsByCourseIdAndCourseRegister_UserId(courseId, userId);
	    if (!registered) {
	        throw new RuntimeException("You cannot leave feedback without registering for the course.");
	    }

	    // Prevent duplicate feedback
	    if (courseFeedbackRepository.existsByCourseIdAndUserId(courseId, userId)) {
	        throw new RuntimeException("You have already submitted feedback for this course.");
	    }

	    CourseFeedback feedback = new CourseFeedback();
	    feedback.setCourseId(courseId);
	    feedback.setUserId(userId);
	    feedback.setRating(rating);
	    feedback.setComment(comment);

	    return courseFeedbackRepository.save(feedback);
	}
	public List<CourseFeedback> getFeedbackForCourse(Long courseId) {
        return courseFeedbackRepository.findByCourseId(courseId);
    }

    public List<CourseFeedback> getFeedbackByUser(Long userId) {
        return courseFeedbackRepository.findByUserId(userId);
    }

    // UPDATE
    @Transactional
    public CourseFeedback updateFeedback(Long feedbackId, Long userId, int rating, String comment) {
        CourseFeedback feedback = courseFeedbackRepository.findById(feedbackId)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));

        if (!feedback.getUserId().equals(userId)) {
            throw new RuntimeException("You are not allowed to edit this feedback");
        }

        feedback.setRating(rating);
        feedback.setComment(comment);
//        feedback.setUpdatedAt(LocalDateTime.now());

        return courseFeedbackRepository.save(feedback);
    }

    // DELETE
    @Transactional
    public void deleteFeedback(Long feedbackId, Long userId, boolean isAdmin) {
        CourseFeedback feedback = courseFeedbackRepository.findById(feedbackId)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));

        if (!isAdmin && !feedback.getUserId().equals(userId)) {
            throw new RuntimeException("You are not allowed to delete this feedback");
        }

        courseFeedbackRepository.delete(feedback);
    }


}
