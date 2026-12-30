package ies.adminApi.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PlanFormDto {

	private String planCategory;
	private String planName;
	private LocalDate planStartDate;
	private LocalDate planEndDate;
}
