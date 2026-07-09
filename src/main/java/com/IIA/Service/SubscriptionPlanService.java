package com.IIA.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Models.SubscriptionPlan;
import com.IIA.Repositories.SubscriptionPlanRepository;


@Service
public class SubscriptionPlanService {

    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;

    public List<SubscriptionPlan> getAllPlans() {
        return subscriptionPlanRepository.findAll();
    }

    public Optional<SubscriptionPlan> getPlanById(Long id) {
        return subscriptionPlanRepository.findById(id);
    }

    public SubscriptionPlan createPlan(SubscriptionPlan plan) {
        return subscriptionPlanRepository.save(plan);
    }

    public SubscriptionPlan updatePlan(Long id, SubscriptionPlan planDetails) {
        return subscriptionPlanRepository.findById(id).map(plan -> {
        	if(planDetails.getName() !=null) {
        		plan.setName(planDetails.getName());
        	}
            if(planDetails.getPlanType()!=null) {
            	 plan.setPlanType(planDetails.getPlanType());
            }
            if(planDetails.getPrice()!=null) {
            	plan.setPrice(planDetails.getPrice());
            }
            
            if(planDetails.getDays()!=null) {
            	plan.setDays(planDetails.getDays());
            }
            if(planDetails.getBusinessModules()!=null) {
            	plan.setBusinessModules(planDetails.getBusinessModules());
            }
            
            return subscriptionPlanRepository.save(plan);
        }).orElseThrow(() -> new RuntimeException("Subscription Plan not found with id " + id));
    }

    public void deletePlan(Long id) {
        subscriptionPlanRepository.deleteById(id);
    }
}

