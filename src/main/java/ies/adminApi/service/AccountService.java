package ies.adminApi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ies.adminApi.dto.UnlockAccountDto;
import ies.adminApi.dto.UserAccountDto;
import ies.adminApi.entity.UserEntity;
import ies.adminApi.repository.UserRepository;
import ies.adminApi.utils.EmailUtils;

@Service
public class AccountService {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private EmailUtils emailUtils;

	//this method is used to sign in a new case-worker
	public boolean createUserAccount(UserAccountDto accFrom)
	{
		UserEntity entity=new UserEntity();
		BeanUtils.copyProperties(accFrom, entity);
		
		//set random password
		entity.setPwd(generatePwd());
		//set  account status
		entity.setAcctStatus("LOCKED");
		entity.setActiveSwitch("Y");
		userRepo.save(entity);
		
		//send email to unlock account
		String subject="account is unlocked";
		String body="";
		
		return emailUtils.sendEmail(subject,body,accFrom.getEmail());
	}
	
	//  this method is used to fetch account details 
	public List<UserAccountDto> fetchAccount()
	{
		List<UserEntity> entities=userRepo.findAll();
		
		List<UserAccountDto> usersList=new ArrayList<>();
		
		for(UserEntity userEntity:entities)
		{
			UserAccountDto user=new UserAccountDto();
			BeanUtils.copyProperties(userEntity, user);
			usersList.add(user);
		}
		return usersList;
	}
	
	
	// this method is used to  get A details of User by the id
	public UserAccountDto getAccountUserById(Long accId)
	{
		Optional<UserEntity> optional=userRepo.findById(accId);
	
		if(optional.isPresent())
		{
			UserEntity userEntity=optional.get();
			UserAccountDto user=new UserAccountDto();
			BeanUtils.copyProperties(userEntity, user);
			return user;
		}
		
		return null;
	}
	
	// this method is used to change Account Status (Active/DeActive)
	public String changeAccStatus(Long accId, String status)
	{
		UserEntity userEntity=userRepo.findById(accId).orElse(null);
		
		 if (userEntity == null) {
		        return "Account not found";
		    }
		 
		userEntity.setAcctStatus(status);
		userRepo.save(userEntity);
				
		return "Account Status updated Success";
	}
	
	
	// this method is used to unlock locked account
	public String unlockUserAcc(UnlockAccountDto unlockAcc)
	{
		UserEntity userEntity=userRepo.findByEmail(unlockAcc.getEmail());
		
		userEntity.setPwd(unlockAcc.getNewPwd());
		userEntity.setAcctStatus("UNLOCKED");
		
		userRepo.save(userEntity);
		
		return "Account unlocked success!";
	}
	
	// this method is used to generate radom string for password
	private String generatePwd()
	{
		
	    String uperAlphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	    String lowerAlphabet = "abcdefghijklmnopqrstuvwxyz";
	    String number = "0123456789";
	    
	    StringBuilder sb = new StringBuilder();
	    
	    String alphanumberic= uperAlphabet+number+lowerAlphabet;
	    
	    Random random = new Random();
	  
	    int length = 8;

	    for(int i = 0; i < length; i++) {
    
	      int index = random.nextInt(alphanumberic.length());     
	  
	      char randomChar = alphanumberic.charAt(index);
	      sb.append(randomChar);
	    }
	    
	    return sb.toString();
	  }
	
	
}
