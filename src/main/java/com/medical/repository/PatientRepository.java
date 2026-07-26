package com.medical.repository;

import com.medical.entity.Patient;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {

	List<Patient> findByNameContainingIgnoreCase(String name);
}
