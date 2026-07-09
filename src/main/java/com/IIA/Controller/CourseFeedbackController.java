package com.IIA.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Service.CourseFeedbackService;

@RestController
@RequestMapping("/feedback")
public class CourseFeedbackController {

	@Autowired
    private CourseFeedbackService feedbackService;

    @PostMapping("/{courseId}")
    public ResponseEntity<?> createFeedback(
            @PathVariable Long courseId,
            @RequestParam int rating,
            @RequestParam String comment) {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(feedbackService.addFeedback(userId, courseId, rating, comment));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<?> getCourseFeedback(@PathVariable Long courseId) {
        return ResponseEntity.ok(feedbackService.getFeedbackForCourse(courseId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserFeedback(@PathVariable Long userId) {
        return ResponseEntity.ok(feedbackService.getFeedbackByUser(userId));
    }

    @PutMapping("/{feedbackId}")
    public ResponseEntity<?> updateFeedback(
            @PathVariable Long feedbackId,
            @RequestParam int rating,
            @RequestParam String comment) {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(feedbackService.updateFeedback(feedbackId, userId, rating, comment));
    }

    @DeleteMapping("/{feedbackId}")
    public ResponseEntity<?> deleteFeedback(@PathVariable Long feedbackId) {
        Long userId = getCurrentUserId();
        boolean isAdmin = checkIfCurrentUserIsAdmin();
        feedbackService.deleteFeedback(feedbackId, userId, isAdmin);
        return ResponseEntity.ok("Feedback deleted successfully");
    }

    // Dummy methods for user auth
    private Long getCurrentUserId() {
        return 1L; // Replace with actual auth logic
    }

    private boolean checkIfCurrentUserIsAdmin() {
        return false; // Replace with actual role check
    }
}

