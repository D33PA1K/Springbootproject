package com.deepak.springboot.service;

import com.deepak.springboot.dto.RequiredResponse;
import com.deepak.springboot.dto.VaccinationDto;

public interface VaccinationService {

    VaccinationDto insert(VaccinationDto vaccinationDto);

    VaccinationDto getByVaccinationCenterIdd(Integer id);

    RequiredResponse getByVaccId(Integer id);
}