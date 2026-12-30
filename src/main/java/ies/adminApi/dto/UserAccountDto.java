package ies.adminApi.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class UserAccountDto {
	
	private String fullName;
    private String email;
    private Long mobileNo;
    private String gender;
    private LocalDate dob;
    private Long ssnNumber;
    private String activeSw;
    private Long roleId;

}
