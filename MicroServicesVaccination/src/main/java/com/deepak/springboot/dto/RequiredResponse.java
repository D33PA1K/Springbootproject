package com.deepak.springboot.dto;

import java.util.List;

public class RequiredResponse {
	VaccinationDto vaccinationDto;
	List<CitizenDto> citizenDto;
	
	
	public VaccinationDto getVaccinationDto() {
		return vaccinationDto;
	}
	public void setVaccinationDto(VaccinationDto vaccinationDto) {
		this.vaccinationDto = vaccinationDto;
	}
	public List<CitizenDto> getCitizenDto() {
		return citizenDto;
	}
	public void setCitizenDto(List<CitizenDto> citizenDto) {
		this.citizenDto = citizenDto;
	}
}
