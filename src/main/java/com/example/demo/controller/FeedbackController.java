package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Feedback;
import com.example.demo.service.FeedbackService;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

	@Autowired
	private FeedbackService feedbackService;
	
	@GetMapping
	public List<Feedback> getAllFeedbacks(){
		return feedbackService.getAllFeedbacks();
	}
	
	@GetMapping("/{id}")
	public Feedback getFeedbackById(@PathVariable Long id) {
		return feedbackService.getFeedbackById(id);
	}
	
	@PostMapping
	public Feedback addFeedback (@RequestBody Feedback feedback) {
		return feedbackService.addFeedback(feedback);
	}
	
	@PutMapping("/{id}")
	public Feedback updateFeedback(@PathVariable Long id, @RequestBody  Feedback updatedFeedback) {
		return feedbackService.updateFeedback(id, updatedFeedback);
	}
	
	@DeleteMapping("/{id}")
	public String deleteFeedback(@PathVariable Long id) {
		 feedbackService.deleteFeedback(id);
		 return "Feedback deleted with this id " + id;
	}
	
}
