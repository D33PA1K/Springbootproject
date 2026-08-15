package com.deepak.springboot.service;

import java.util.List;

import com.deepak.springboot.dto.CitizenDto;
import com.deepak.springboot.entity.Citizen;

public interface CitizenService {
	public CitizenDto insert(CitizenDto citizendto);
	public 	List<CitizenDto> findByVaccinationCenterId(Integer id);

}
