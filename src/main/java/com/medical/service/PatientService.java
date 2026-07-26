package com.medical.service;

import com.medical.dto.PatientRequest;
import com.medical.entity.Patient;
import com.medical.repository.PatientRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientService {

	private final PatientRepository patientRepository;

	public Patient save(PatientRequest request) {
		log.trace("Saving patient {}", request.getName());
		Patient patient = Patient.builder()
			.name(request.getName())
			.age(request.getAge())
			.build();
		return patientRepository.save(patient);
	}

	public List<Patient> searchByName(String name) {
		log.trace("Searching patients by name {}", name);
		return patientRepository.findByNameContainingIgnoreCase(name);
	}
}
