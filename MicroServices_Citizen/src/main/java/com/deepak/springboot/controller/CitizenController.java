package com.deepak.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deepak.springboot.dto.CitizenDto;
import com.deepak.springboot.service.CitizenService;

@RestController
@RequestMapping("/citizen")
public class CitizenController {

    @Autowired
    private CitizenService citizenService;

    @PostMapping
    public ResponseEntity<CitizenDto> addCitizen(@RequestBody CitizenDto citizenDto) {

        CitizenDto created = citizenService.insert(citizenDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/center/{vaccinationCenterId}")
    public ResponseEntity<List<CitizenDto>> citizenDetails(
            @PathVariable Integer vaccinationCenterId) {

        List<CitizenDto> gotIt =
                citizenService.findByVaccinationCenterId(vaccinationCenterId);

        return ResponseEntity.status(HttpStatus.OK).body(gotIt);
    }
}