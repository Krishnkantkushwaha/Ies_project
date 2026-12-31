package ies.adminApi.restController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ies.adminApi.dto.PlanFormDto;
import ies.adminApi.service.PlanServices;

@RestController
@RequestMapping("/api/admin/plans")
public class PlanRestController {

	@Autowired
	private PlanServices planServ;
	
	@PostMapping("/createPlans")
	public ResponseEntity<String> createPlan(@RequestBody PlanFormDto plan)
	{
		boolean result =planServ.createPlan(plan);
		
		if(result)
		{
			return ResponseEntity.status(HttpStatus.CREATED)
					.body("plan created successfully!");
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body("Unable to create plan");
	}
	
	@GetMapping("/getPlans")
	public ResponseEntity<List<PlanFormDto>> fetchPlans()
	{
		List<PlanFormDto> plans=planServ.fetchPlans();
		
		return ResponseEntity.ok(plans);
	}
	
	@GetMapping("/{planId}")
	public ResponseEntity<PlanFormDto> getPlanById(@PathVariable("planId") Long planId)
	{
		PlanFormDto plan=planServ.getPlanById(planId);
		
		return ResponseEntity.ok(plan);
	}
	
	@PutMapping("/{planId}/{status}")
	public ResponseEntity<String> changePlanStatus(@PathVariable("planId") Long planId, @RequestParam("status") String status)
	{
		String message=planServ.changePlanStatus(planId, status) ;
		return ResponseEntity.ok(message);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
