package ies.adminApi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ies.adminApi.dto.PlanFormDto;

@Service
public class PlanServices {

	public boolean createPlan(PlanFormDto plan)
	{
		return true;
	}
	
	public List<PlanFormDto> fetchPlans()
	{
		return null;
	}
	
	public PlanFormDto getPlanById(Long planId)
	{
		return null;
	}
	
	public String changePlanStatus(Long planId, String status)
	{
		return "plan changed";
	}
}
