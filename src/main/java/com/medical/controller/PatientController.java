package com.medical.controller;

import com.medical.dto.PatientRequest;
import com.medical.dto.PatientResponse;
import com.medical.entity.Patient;
import com.medical.service.PatientService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

	private final PatientService patientService;

	@PostMapping
	public ResponseEntity<PatientResponse> addPatient(@Valid @RequestBody PatientRequest request) {
		log.info("Received patient submission for {}", request.getName());
		if (request.getAge() > 120) {
			log.warn("Patient age exceeds business threshold: {}", request.getAge());
		}
		Patient savedPatient = patientService.save(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(PatientResponse.from(savedPatient));
	}

	@GetMapping
	public List<PatientResponse> searchPatients(@RequestParam String name) {
		return patientService.searchByName(name).stream().map(PatientResponse::from).toList();
	}

	@GetMapping("/divide/{left}/{right}")
	public Integer divide(@PathVariable int left, @PathVariable int right) {
		return left / right;
	}
}
