package ies.adminApi.dto;

import lombok.Data;

@Data
public class UnlockAccountDto {

	 	private String email;
	    private String tempPwd;
	    private String newPwd;
	    private String confirmPwd;
}
