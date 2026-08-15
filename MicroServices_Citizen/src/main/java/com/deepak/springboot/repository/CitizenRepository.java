package com.deepak.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deepak.springboot.entity.Citizen;

@Repository
public interface CitizenRepository extends JpaRepository<Citizen, Integer> {
	List<Citizen> findByVaccinationCenterId(Integer vaccinationCenterId);
}
