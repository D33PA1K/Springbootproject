package com.deepak.springboot.serviceimpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.deepak.springboot.dto.CitizenDto;
import com.deepak.springboot.dto.RequiredResponse;
import com.deepak.springboot.dto.VaccinationDto;
import com.deepak.springboot.entity.VaccinationCenter;
import com.deepak.springboot.repository.VaccinationRepository;
import com.deepak.springboot.service.VaccinationService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class VaccinationServiceImpl implements VaccinationService {

    private static final String CITIZEN_SERVICE = "MICROSERVICES-CITIZEN";

    @Autowired
    private VaccinationRepository vaccinationRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public VaccinationDto insert(VaccinationDto vaccinationDto) {

        VaccinationCenter vaccinationCenter = VaccinationCenter.builder()
                .vaccinationCenterName(vaccinationDto.getVaccinationCenterName())
                .centerAddress(vaccinationDto.getCenterAddress())
                .vaccinationCenterId(vaccinationDto.getVaccinationCenterId())
                .build();

        VaccinationCenter saved = vaccinationRepository.save(vaccinationCenter);

        return convertToDto(saved);
    }

    @Override
    public VaccinationDto getByVaccinationCenterIdd(Integer id) {

        VaccinationCenter vaccinationCenter =
                vaccinationRepository.findByVaccinationCenterId(id);

        if (vaccinationCenter == null) {
            return null;
        }

        return convertToDto(vaccinationCenter);
    }

    @Override
    @CircuitBreaker(name = CITIZEN_SERVICE, fallbackMethod = "fallbackCitizenData")
    public RequiredResponse getByVaccId(Integer id) {

        RequiredResponse response = new RequiredResponse();

        VaccinationCenter vaccinationCenter =
                vaccinationRepository.findByVaccinationCenterId(id);

        if (vaccinationCenter == null) {
            return null;
        }

        VaccinationDto vaccinationDto = convertToDto(vaccinationCenter);
        response.setVaccinationDto(vaccinationDto);

        CitizenDto[] citizenArray = restTemplate.getForObject(
                "http://MICROSERVICES-CITIZEN/citizen/center/" + id,
                CitizenDto[].class
        );

        List<CitizenDto> citizenList = new ArrayList<>();

        if (citizenArray != null) {
            citizenList = Arrays.asList(citizenArray);
        }

        response.setCitizenDto(citizenList);

        return response;
    }

    public RequiredResponse fallbackCitizenData(Integer id, Throwable throwable) {

        System.out.println("Citizen Service is down: " + throwable.getMessage());

        RequiredResponse response = new RequiredResponse();

        VaccinationCenter vaccinationCenter =
                vaccinationRepository.findByVaccinationCenterId(id);

        if (vaccinationCenter == null) {
            return null;
        }

        VaccinationDto vaccinationDto = convertToDto(vaccinationCenter);

        response.setVaccinationDto(vaccinationDto);

        response.setCitizenDto(new ArrayList<>());

        return response;
    }

    private VaccinationDto convertToDto(VaccinationCenter vaccinationCenter) {

        return VaccinationDto.builder()
                .id(vaccinationCenter.getId())
                .vaccinationCenterName(vaccinationCenter.getVaccinationCenterName())
                .centerAddress(vaccinationCenter.getCenterAddress())
                .vaccinationCenterId(vaccinationCenter.getVaccinationCenterId())
                .build();
    }
}