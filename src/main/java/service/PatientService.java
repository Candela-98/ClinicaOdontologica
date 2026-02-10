package service;

import dao.Idao;
import model.Patient;

import java.util.List;

public class PatientService {

    private Idao<Patient> patientIdao;

    public PatientService(Idao<Patient> patientIdao) {
        this.patientIdao = patientIdao;
    }

    public Patient save(Patient patient) {
        return patientIdao.save(patient);
    }

    public Patient findById(Integer id) {
        return patientIdao.findById(id);
    }

    public void update(Patient patient) {
        patientIdao.update(patient);
    }

    public void delete(Integer id) {
        patientIdao.delete(id);
    }

    public List<Patient> findAll() {
        return patientIdao.findAll();
    }
}
