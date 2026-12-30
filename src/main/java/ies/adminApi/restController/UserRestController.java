package ies.adminApi.restController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ies.adminApi.dto.DashboardCardDto;
import ies.adminApi.dto.LoginFormDto;
import ies.adminApi.dto.UserAccountDto;
import ies.adminApi.service.AccountService;
import ies.adminApi.service.UserService;

@RestController
@RequestMapping("/api/admin/user")
public class UserRestController {

	@Autowired
	private UserService userServ;
	
	@Autowired
	private AccountService accServ;
	
	@PostMapping("/login")
	public String login(@RequestBody LoginFormDto loginDto)
	{
		String status=userServ.login(loginDto);
		if(status.equals("SUCCESS"))
		{
			return "redirect:/dashboard?email="+loginDto.getEmail();
		}
		else {
			return status;
		}
	}
	
	
	@GetMapping("/dashboard")
	public ResponseEntity<DashboardCardDto> buildDashboard(@RequestParam("email") String email)
	{
		UserAccountDto user=userServ.getUserByEmail(email);
		DashboardCardDto dashDto=userServ.fetchDashboardInfo();
		dashDto.setUser(user);
		return new ResponseEntity<>(dashDto,HttpStatus.OK);	
		
	}
}
