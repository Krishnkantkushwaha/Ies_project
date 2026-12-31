package ies.ARApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ies.ARApi.entity.EligibilityEntity;

@Repository
public interface EligibilityRepository extends JpaRepository<EligibilityEntity, Long>{

}
