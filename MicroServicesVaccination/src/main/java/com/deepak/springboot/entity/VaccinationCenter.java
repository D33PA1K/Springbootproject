package com.deepak.springboot.entity;

import com.deepak.springboot.dto.VaccinationDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="vaccinationcenter")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VaccinationCenter {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String vaccinationCenterName;
	private String centerAddress;
	private Integer vaccinationCenterId;
	
}
