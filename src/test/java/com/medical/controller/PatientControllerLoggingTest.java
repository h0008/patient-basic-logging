package com.medical.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

import com.medical.PatientBasicLoggingApplication;
import com.medical.dto.PatientRequest;
import com.medical.entity.Patient;
import com.medical.service.PatientService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

@SpringBootTest(classes = PatientBasicLoggingApplication.class)
@ExtendWith(OutputCaptureExtension.class)
class PatientControllerLoggingTest {

	@Autowired
	private PatientController patientController;

	@MockBean
	private PatientService patientService;

	@Test
	void addPatient_logsInfoAndWarnWhenAgeIsTooHigh(CapturedOutput output) {
		given(patientService.save(any(PatientRequest.class)))
			.willReturn(Patient.builder().id(1L).name("Alice").age(121).build());

		patientController.addPatient(new PatientRequest("Alice", 121));

		assertThat(output).contains("Received patient submission for Alice");
		assertThat(output).contains("Patient age exceeds business threshold: 121");
	}
}
