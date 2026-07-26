package com.medical.dto;

import com.medical.entity.Patient;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class PatientResponse {
	long id;
	String name;
	int age;

	public static PatientResponse from(Patient patient) {
		return PatientResponse.builder()
			.id(patient.getId())
			.name(patient.getName())
			.age(patient.getAge())
			.build();
	}
}
