package ies.adminApi.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.ManyToAny;
import org.hibernate.annotations.Changelog.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="ies_plan")
public class PlanEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long planId;
	
	private String planName;
	
	private String planCategory;
	
	private String planActiveStatus="ACTIVE";
	
	private LocalDate planStartDate;
	private LocalDate planEndDate;
		
		
	private Long updatedBy;
	
	@CreationTimestamp
	@Column(updatable = false, nullable = false)
	private LocalDate createDate;
	
	@Timestamp
	private LocalDate updateDate;
	
	
	@ManyToAny
	@JoinColumn(name="user_id")
	private UserEntity userEntity;
}
