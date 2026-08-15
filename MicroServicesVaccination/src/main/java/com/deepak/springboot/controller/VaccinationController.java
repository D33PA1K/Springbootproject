package com.deepak.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deepak.springboot.dto.RequiredResponse;
import com.deepak.springboot.dto.VaccinationDto;
import com.deepak.springboot.service.VaccinationService;

@RestController
@RequestMapping("/vaccination")
public class VaccinationController {

    @Autowired
    private VaccinationService vaccinationService;

    @PostMapping
    public ResponseEntity<VaccinationDto> create(@RequestBody VaccinationDto vaccinationDto) {

        VaccinationDto created = vaccinationService.insert(vaccinationDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VaccinationDto> getByVaccinationCenterId(@PathVariable Integer id) {

        VaccinationDto vaccinationDto = vaccinationService.getByVaccinationCenterIdd(id);

        if (vaccinationDto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(vaccinationDto);
    }

    @GetMapping("/with-citizens/{id}")
    public ResponseEntity<RequiredResponse> getVaccinationCenterWithCitizens(@PathVariable Integer id) {

        RequiredResponse response = vaccinationService.getByVaccId(id);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }
}