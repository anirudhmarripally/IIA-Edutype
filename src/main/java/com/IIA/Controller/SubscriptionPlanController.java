package com.IIA.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.SubscriptionPlan;
import com.IIA.Service.SubscriptionPlanService;
@CrossOrigin
@RestController
@RequestMapping("/api/subscription-plans")
public class SubscriptionPlanController {
	 @Autowired
	    private SubscriptionPlanService subscriptionPlanService;

	    @GetMapping
	    public List<SubscriptionPlan> getAllPlans() {
	        return subscriptionPlanService.getAllPlans();
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<SubscriptionPlan> getPlanById(@PathVariable Long id) {
	        Optional<SubscriptionPlan> plan = subscriptionPlanService.getPlanById(id);
	        return plan.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	    }

	    @PostMapping
	    public SubscriptionPlan createPlan(@RequestBody SubscriptionPlan plan) {
	        return subscriptionPlanService.createPlan(plan);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<SubscriptionPlan> updatePlan(@PathVariable Long id, @RequestBody SubscriptionPlan planDetails) {
	        try {
	            SubscriptionPlan updatedPlan = subscriptionPlanService.updatePlan(id, planDetails);
	            return ResponseEntity.ok(updatedPlan);
	        } catch (RuntimeException e) {
	            return ResponseEntity.notFound().build();
	        }
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deletePlan(@PathVariable Long id) {
	        subscriptionPlanService.deletePlan(id);
	        return ResponseEntity.noContent().build();
	    }
}
