package ies.adminApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ies.adminApi.entity.EligibilityEntity;

@Repository
public interface EligibilityRepository extends JpaRepository<EligibilityEntity, Long>{

}
