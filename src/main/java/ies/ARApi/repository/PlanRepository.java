package ies.ARApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ies.ARApi.entity.PlanEntity;

@Repository
public interface PlanRepository extends JpaRepository<PlanEntity, Long>{

}
