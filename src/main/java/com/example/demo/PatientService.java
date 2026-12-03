package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient ajouter(Patient patient) {
        patient.setId(null);
        return repository.save(patient);
    }

    public List<Patient> lister() {
        return repository.findAll();
    }

    public Patient trouverParId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient introuvable : " + id));
    }

    public Patient modifier(Long id, Patient patient) {
        trouverParId(id);
        patient.setId(id);
        return repository.save(patient);
    }

    public void supprimer(Long id) {
        trouverParId(id);
        repository.deleteById(id);
    }
}
