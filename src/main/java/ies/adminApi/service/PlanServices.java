package ies.adminApi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ies.adminApi.dto.PlanFormDto;
import ies.adminApi.entity.PlanEntity;
import ies.adminApi.repository.PlanRepository;

@Service

public class PlanServices {
	
	@Autowired
	private PlanRepository planRepo;
	

	public boolean createPlan(PlanFormDto plan)
	{
		
		if (plan == null) {
            throw new IllegalArgumentException("Plan details are required");
        }

        if (plan.getPlanStartDate() != null
                && plan.getPlanEndDate() != null
                && plan.getPlanEndDate().isBefore(plan.getPlanStartDate())) 
        {
        	
            throw new IllegalArgumentException("Plan end date cannot be before start date");
        }

        PlanEntity entity = new PlanEntity();

        entity.setPlanName(plan.getPlanName());
        entity.setPlanCategory(plan.getPlanCategory());
        entity.setPlanStartDate(plan.getPlanStartDate());
        entity.setPlanEndDate(plan.getPlanEndDate());
        entity.setPlanActiveStatus("ACTIVE");

        planRepo.save(entity);

        return true;
    }

	
	public List<PlanFormDto> fetchPlans()
	{
		 List<PlanEntity> plans = planRepo.findAll();

	     List<PlanFormDto> planList=new ArrayList<>();
	     
	     for(PlanEntity planEntity:plans)
			{
				PlanFormDto plan=new PlanFormDto();
				BeanUtils.copyProperties(planEntity, plan);
				planList.add(plan);
			}
			return planList;
	}
	
	public PlanFormDto getPlanById(Long planId)
	{
		 PlanEntity entity = planRepo.findById(planId)
	          .orElseThrow(() ->
	               new RuntimeException("Plan not found with ID: " + planId));

	        return convertToDto(entity);
	}
	
	public String changePlanStatus(Long planId, String status)
	{

        if (!"ACTIVE".equalsIgnoreCase(status) && !"INACTIVE".equalsIgnoreCase(status)) {
            throw new IllegalArgumentException("Status must be ACTIVE or INACTIVE");
        }

        PlanEntity entity = planRepo.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found with ID: " + planId));

        entity.setPlanActiveStatus(status.toUpperCase());

        planRepo.save(entity);

        return "Plan status changed successfully";
	}
	
	
	private PlanFormDto convertToDto(PlanEntity entity) {

	    PlanFormDto dto = new PlanFormDto();

	    dto.setPlanName(entity.getPlanName());
	    dto.setPlanCategory(entity.getPlanCategory());
	    dto.setPlanStartDate(entity.getPlanStartDate());
	    dto.setPlanEndDate(entity.getPlanEndDate());

	    return dto;
	}
}
