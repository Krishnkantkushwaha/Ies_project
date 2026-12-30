package ies.adminApi.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class DashboardCardDto {
	
	private Long plansCnt;
	private Long approvedCnt;
	private Long deniedCnt;
	private Double beniftAmtGiven;
	
	private UserAccountDto user;
}
