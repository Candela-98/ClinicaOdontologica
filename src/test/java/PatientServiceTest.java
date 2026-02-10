import dao.AccesoADatos;
import dao.impl.PatientDaoH2;
import model.Patient;
import org.junit.jupiter.api.Test;
import service.PatientService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PatientServiceTest {

    PatientService patientService = new PatientService(new PatientDaoH2());

    @Test
    void save() {

        AccesoADatos.CreateTables();
        Patient patient = new Patient();
        patient.setName("Luciana");
        patient.setLastname("Gomez");
        patient.setCardIdentity("33445566");
        patient.setAdmissionDate(LocalDate.of(2024, 6, 24));

        patientService.save(patient);
        assertNotNull(patient.getId());
    }

    @Test
    void findById() {
        Patient patient = patientService.findById(1);
        assertNotNull(patient);
    }

    @Test
    void update() {
        Patient patient = new Patient();
        patient.setId(2);
        patient.setName("Ana Maria");
        patient.setLastname("Suarez");
        patient.setCardIdentity("77889900");
        patient.setAdmissionDate(LocalDate.of(2024, 6, 25));
        patientService.update(patient);

        assertNotNull(patient);
        assertEquals(true, patient.getName().equals("Ana Maria") && patient.getLastname().equals("Suarez")
                && patient.getCardIdentity().equals("77889900"));
    }

    @Test
    void delete() {
        Patient patientDeleted = patientService.findById(3);

        assertNull(patientDeleted);
    }

    @Test
    void findAll() {
        List<Patient> patientList = patientService.findAll();

        assertTrue(patientList.size()>0);
    }
}