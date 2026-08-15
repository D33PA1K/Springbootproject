package com.deepak.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deepak.springboot.entity.VaccinationCenter;

@Repository
public interface VaccinationRepository extends JpaRepository<VaccinationCenter, Integer> {

    VaccinationCenter findByVaccinationCenterId(Integer vaccinationCenterId);
}