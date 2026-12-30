package ies.adminApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ies.adminApi.entity.PlanEntity;

@Repository
public interface PlanRepository extends JpaRepository<PlanEntity, Long>{

}
