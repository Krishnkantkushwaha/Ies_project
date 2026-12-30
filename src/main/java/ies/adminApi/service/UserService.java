package ies.adminApi.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ies.adminApi.dto.DashboardCardDto;
import ies.adminApi.dto.LoginFormDto;
import ies.adminApi.dto.UserAccountDto;
import ies.adminApi.entity.EligibilityEntity;
import ies.adminApi.entity.UserEntity;
import ies.adminApi.repository.EligibilityRepository;
import ies.adminApi.repository.PlanRepository;
import ies.adminApi.repository.UserRepository;
import ies.adminApi.utils.EmailUtils;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private EmailUtils emailUtils;
	
	@Autowired
	private PlanRepository planRepo;
	
	@Autowired
	private EligibilityRepository eligRepo;
	
	
	public String login(LoginFormDto loginF)
	{
		
		UserEntity entity=userRepo.findByEmailAndPwd(loginF.getEmail(), loginF.getPwd());
		if(entity==null)
		{
			return "Invlid Credentials! Email or password are not correct";
		}
		
		if("Y".equals(entity.getActiveSwitch()) && "UNLOCKED".equals(entity.getAcctStatus()))
				return "success";
		
		else {
			return "account locked/ in-active";
		}
		
	}
	
	
	public boolean recoverPwd( String email)
	{
		UserEntity entity=userRepo.findByEmail(email);
		
		if(entity==null)
		{
			return false;
		}
		else {
			String subject="";
			String body="";
			return emailUtils.sendEmail(subject, body, email);
		}		
	}
	
	
	public DashboardCardDto fetchDashboardInfo()
	{
		Long plansCount =planRepo.count();
		
		List<EligibilityEntity> eligList=eligRepo.findAll();
		
		Long approveCnt=eligList.stream().filter(ed->ed.getPlanStatus().equals("APROVED")).count();
		
		Long deniedCnt=eligList.stream().filter(ed->ed.getPlanStatus().equals("DENIED")).count();
		
		Double benefitAmt=eligList.stream().mapToDouble(ed->ed.getBenefitAmt()).sum();
				
		DashboardCardDto card=new DashboardCardDto();
		
		card.setPlansCnt(plansCount);
		card.setApprovedCnt(approveCnt);
		card.setDeniedCnt(deniedCnt);
		card.setBeniftAmtGiven(benefitAmt);
	
		return card;
	}
	
	public UserAccountDto getUserByEmail(String email)
	{
		UserEntity entity=userRepo.findByEmail(email);
		
		UserAccountDto user=new UserAccountDto();
		BeanUtils.copyProperties(entity, user);
		return user;
		
	}
	
	
	
}
