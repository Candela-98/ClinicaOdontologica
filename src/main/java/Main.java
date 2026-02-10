import dao.AccesoADatos;
import dao.impl.DentistDaoH2;
import dao.impl.PatientDaoH2;
import model.Dentist;
import model.Patient;
import service.DentistService;
import service.PatientService;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        //Creamos el servicio de Dentistas usando el DAO de H2
        DentistService dentistService = new DentistService(new DentistDaoH2());

        //Creamos las tablas
        AccesoADatos.CreateTables();

        System.out.println("-----GESTION DE ODONTOLOGOS-----");

        //Ahoramos vamos a agregar algunos odontologos
        Dentist dentist1 = new Dentist(12345, "Juan", "Perez");
        Dentist dentist2 = new Dentist(67890, "Maria", "Gomez");
        Dentist dentist3 = new Dentist(54321, "Carlos", "Lopez");
        Dentist dentist4 = new Dentist(98765, "Lidia", "Metzler");

        //guardamos los odontologos en la base de datos
        dentistService.save(dentist1);
        dentistService.save(dentist2);
        dentistService.save(dentist3);
        dentistService.save(dentist4);

        //Ahora vamos a buscar un odontologo por ID
        int id = 2;
        dentistService.findById(id);

        //Ahora actualizamos un odontologo

        String updateName = "Juan Carlos";
        String updateLastname = "Leguizamón";
        dentist1.setName(updateName);
        dentist1.setLastname(updateLastname);
        dentistService.update(dentist1);
        System.out.println("El nombre actualizado es: " + updateName + " " + updateLastname);

        //Finalmente, eliminamos un odontologo por ID
        int deleteId = 3;
        dentistService.delete(deleteId);
        System.out.println("Se elimino el odontologo con ID: " + deleteId);

        //Ahora vamos a consultar todos los odontologos
        dentistService.findAll();

        System.out.println("--------------------------------");
        System.out.println("-----GESTION DE PACIENTES-----");
        System.out.println("--------------------------------");

        //Ahora vamos a agregar algunos pacientes
        PatientService patientService = new PatientService(new PatientDaoH2());
        AccesoADatos.CreateTables();
        Patient patient1 = new Patient("Luis", "Martinez", "45637789", LocalDate.of(2023,10,01));
        Patient patient2 = new Patient("Ana", "Rodriguez", "12345678", LocalDate.of(2022,06,20));
        Patient patient3 = new Patient("Sofia", "Gonzalez", "98765432", LocalDate.of(2000,03,31));
        Patient patient4 = new Patient("Miguel", "Torres", "56473829", LocalDate.of(2021,12,15));

        patientService.save(patient1);
        patientService.save(patient2);
        patientService.save(patient3);
        patientService.save(patient4);

        //Ahora vamos a buscar un odontologo por ID
        int idPatient = 2;
        patientService.findById(idPatient);

        //Ahora actualizamos un odontologo

        String updateNamePatiente = "Juan Luis";
        patient1.setName(updateNamePatiente);
        patientService.update(patient1);
        System.out.println("El nombre actualizado es: " + updateNamePatiente);

        //Finalmente, eliminamos un odontologo por ID
        int deleteIdPatient = 3;
        patientService.delete(deleteIdPatient);
        System.out.println("Se elimino el odontologo con ID: " + deleteIdPatient);

        //Ahora vamos a consultar todos los odontologos
        patientService.findAll();
    }
}
