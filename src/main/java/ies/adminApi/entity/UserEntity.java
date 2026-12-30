package ies.adminApi.entity;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.annotations.Changelog.Timestamp;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
@Table(name="ies_user")
public class UserEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userId;
	
	private String fullName;
	
	private String email;
	
	private String pwd;
	
	private Long mobileNo ;
	
	private String gender;
	
	private LocalDate dob;
	
	private Long ssnNumber;
	private Long roleId;
	
	private String acctStatus="LOCKED";
	private String activeSwitch="ACTIVE";
	
	private Long createdBy;
	
	private Long updatedBy;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDate createDate;
	
	@Timestamp
	private LocalDate updateDate;
	
	@OneToMany(mappedBy = "userId", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private List<PlanEntity> planEntity;
	
	

}
