package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Feedback;
import com.example.demo.repo.FeedbackRepo;

@Service
public class FeedbackService {

	private final FeedbackRepo feedbackRepo;
	
	public FeedbackService ( FeedbackRepo feedbackRepo) {
		this.feedbackRepo = feedbackRepo;
	}
	
	public List<Feedback> getAllFeedbacks(){
		return feedbackRepo.findAll();
	}
	
	public Feedback getFeedbackById(Long id) {
		return feedbackRepo.findById(id)
				.orElseThrow(()-> new RuntimeException("Feedback not found with id : " + id ));
	}
	
	
	public Feedback addFeedback(Feedback feedback) {
	    return feedbackRepo.save(feedback);
	}
	
	
	public Feedback updateFeedback(Long id, Feedback updatedFeedback) {

	    Feedback existing = feedbackRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Feedback not found with id: " + id));

	    existing.setMessage(updatedFeedback.getMessage());
	    existing.setRating(updatedFeedback.getRating());

	    return feedbackRepo.save(existing);
	}
	
	
	public void deleteFeedback(Long id) {
	    feedbackRepo.deleteById(id);
	}
	
}
