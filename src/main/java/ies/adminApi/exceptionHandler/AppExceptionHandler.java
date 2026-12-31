package ies.adminApi.exceptionHandler;


import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import ies.adminApi.dto.AppExceptionDto;

@RestControllerAdvice
public class AppExceptionHandler {

	private static final Logger logger =LoggerFactory.getLogger(AppExceptionHandler.class);
	
	public ResponseEntity<AppExceptionDto> handleException (String exMsg)
	{
		
		logger.error("Exception Occured : " + exMsg);

		AppExceptionDto ex = new AppExceptionDto();
		ex.setExCode("EX0003");
		ex.setExDesc(exMsg);
		ex.setExDate(LocalDateTime.now());

		return new ResponseEntity<>(ex, HttpStatus.INTERNAL_SERVER_ERROR);
	
	}
	
}
