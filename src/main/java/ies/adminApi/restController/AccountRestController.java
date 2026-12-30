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
import org.springframework.web.bind.annotation.RestController;

import ies.adminApi.dto.UserAccountDto;
import ies.adminApi.service.AccountService;


@RestController
@RequestMapping("/api/admin/acc")
public class AccountRestController {

	@Autowired
	private AccountService accServ;
	
	@PostMapping("/create")	
	public ResponseEntity<String> createAccount(@RequestBody UserAccountDto userDto)
	{
		boolean status=accServ.createUserAccount(userDto);
		if(status) {
			return new ResponseEntity<>("Account crated", HttpStatus.CREATED);
			
		}
		else {
			return new ResponseEntity<>("Account creation failed!", HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}
	
	@GetMapping("/users")
	public ResponseEntity<List<UserAccountDto>> getUsers()
	{
		List<UserAccountDto> userDto=accServ.fetchAccount();
		return new ResponseEntity<>(userDto,HttpStatus.OK);
				
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<UserAccountDto> getUser(@PathVariable("userId") Long userId)
	{
		UserAccountDto userDto=accServ.getAccountUserById(userId);
		
		return new ResponseEntity<>(userDto,HttpStatus.OK);
	
	}
	
	@PutMapping("/user/{userId}/{status}")
	public ResponseEntity<List<UserAccountDto>> updateAccount(@PathVariable("userId") Long userId, @PathVariable("status") String status)
	{
		accServ.changeAccStatus(userId, status);
		List<UserAccountDto> userDto=accServ.fetchAccount();
		return new ResponseEntity<>(userDto,HttpStatus.OK);
		
		
		
	}
}
