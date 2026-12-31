package ies.adminApi.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AppExceptionDto {
	
	private String exCode;

	private String exDesc;
	
	private LocalDateTime exDate;

}
