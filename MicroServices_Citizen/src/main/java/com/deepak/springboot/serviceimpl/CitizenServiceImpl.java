package com.deepak.springboot.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deepak.springboot.dto.CitizenDto;
import com.deepak.springboot.entity.Citizen;
import com.deepak.springboot.repository.CitizenRepository;
import com.deepak.springboot.service.CitizenService;

@Service
public class CitizenServiceImpl implements CitizenService {
	@Autowired
	private CitizenRepository citizenRepository;

	@Override
	public CitizenDto insert(CitizenDto citizendto) {
		
		Citizen citizen = Citizen.builder()
				.citizenName(citizendto.getCitizenName())
				.vaccinationCenterId(citizendto.getVaccinationCenterId())
				.build();
		Citizen saved = citizenRepository.save(citizen);
		return todo(saved);
	}
	
	private CitizenDto todo(Citizen citizen) {
		
		return CitizenDto.builder()
				.id(citizen.getId())
				.citizenName(citizen.getCitizenName())
				.vaccinationCenterId(citizen.getVaccinationCenterId())
				.build();
	}

	@Override
	public List<CitizenDto> findByVaccinationCenterId(Integer id) {
		List<Citizen> fetched =  citizenRepository.findByVaccinationCenterId(id);
		 List<CitizenDto> cdto = new ArrayList<>();
		 for (Citizen citizen : fetched) { 
			CitizenDto values = new CitizenDto();
			values.setCitizenName(citizen.getCitizenName());
			values.setVaccinationCenterId(citizen.getVaccinationCenterId());
			values.setId(citizen.getId());
			cdto.add(values);
		}
		 return cdto;
	}


	
	
	
	
}
