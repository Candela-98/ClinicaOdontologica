import dao.AccesoADatos;
import dao.impl.DentistDaoH2;
import model.Dentist;
import org.junit.jupiter.api.Test;
import service.DentistService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DentistServiceTest {

    //Creamos el servicio de Dentistas usando el DAO de H2
    DentistService dentistService = new DentistService(new DentistDaoH2());

    @Test
    void save() {
        AccesoADatos.CreateTables();
        Dentist dentist = new Dentist();
        dentist.setLicenseNumber(11223);
        dentist.setName("Candela");
        dentist.setLastname("Leguizamon");
        dentistService.save(dentist);
        assertNotNull(dentist.getId());

    }

    @Test
    void findById() {
        Dentist dentist = dentistService.findById(1);
        assertNotNull(dentist);
    }

    @Test
    void update() {
        Dentist dentist = new Dentist();
        dentist.setId(1);
        dentist.setName("Juan Andres");
        dentist.setLastname("Mitre");
        dentist.setLicenseNumber(44556);
        dentistService.update(dentist);

        assertNotNull(dentist);
        assertEquals(true, dentist.getName().equals("Juan Andres") && dentist.getLastname().equals("Mitre")
                && dentist.getLicenseNumber() == 44556);
    }

    @Test
    void delete() {
        Dentist dentistDeleted = dentistService.findById(3);

        assertNull(dentistDeleted);
    }

    @Test
    void findAll() {
        List<Dentist> dentistList = dentistService.findAll();
        assertTrue(dentistList.size()>0);
    }
}