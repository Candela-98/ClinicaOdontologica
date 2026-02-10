package dao.impl;

import dao.AccesoADatos;
import dao.Idao;
import model.Patient;
import org.apache.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PatientDaoH2 implements Idao<Patient> {

    private static final Logger LOGGER = Logger.getLogger(PatientDaoH2.class);
    private static final String SQL_INSERT_PATIENT = "INSERT INTO PATIENTS (NAME, LASTNAME, CARD_IDENTITY, DATE_OF_ADMISSION) VALUES (?, ?, ?, ?)";
    private static final String SQL_SELECT_PATIENT_BY_ID = "SELECT * FROM PATIENTS WHERE ID = ?";
    private static final String SQL_DELETE_PATIENT = "DELETE FROM PATIENTS WHERE ID = ?";
    private static final String SQL_UPDATE_PATIENT = "UPDATE PATIENTS SET NAME = ?, LASTNAME = ?, CARD_IDENTITY = ?, DATE_OF_ADMISSION = ? WHERE ID = ?";
    private static final String SQL_SELECT_ALL_PATIENTS = "SELECT * FROM PATIENTS";

    @Override
    public Patient save(Patient patient) {
        Connection connection = null;

        try {

            LOGGER.info("Se inicia el proceso de guardado del paciente: " + patient.toString());
            // Simulacion de conexion a base de datos y guardado
            connection = AccesoADatos.getConnection();

            PreparedStatement psInsert = connection.prepareStatement(SQL_INSERT_PATIENT, Statement.RETURN_GENERATED_KEYS);
            psInsert.setString(1, patient.getName());
            psInsert.setString(2, patient.getLastname());
            psInsert.setString(3, patient.getCardIdentity());
            psInsert.setDate(4, java.sql.Date.valueOf(patient.getAdmissionDate()));
            psInsert.execute();

            ResultSet rs = psInsert.getGeneratedKeys();
            while (rs.next()) {
                patient.setId(rs.getInt(1));
                LOGGER.info("Paciente guardado con exito: " + patient.toString());
            }

        } catch (Exception e) {
            LOGGER.error("Error al guardar el paciente: " + e.getMessage());
            e.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return patient;
    }

    @Override
    public Patient findById(Integer id) {
        Connection connection = null;
        LOGGER.info("Iniciando la busqueda del paciente con ID: " + id);
        //Creamos el objeto patient que vamos a devolver
        //Es nula al principio ya que no sabemos si lo vamos a encontrar
        Patient patient = null;

        try{
            connection = AccesoADatos.getConnection();

            PreparedStatement psSelect = connection.prepareStatement(SQL_SELECT_PATIENT_BY_ID);
            psSelect.setInt(1, id);
            ResultSet rs = psSelect.executeQuery();

            while (rs.next()) {
                patient = new Patient(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getDate(5).toLocalDate()
                );
                LOGGER.info("Paciente encontrado: " + patient.toString());
            }

        } catch (Exception e) {
            LOGGER.error("Error al buscar al paciente: " + e.getMessage());
            e.printStackTrace();
            return null;
        }finally {
            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return patient;
    }

    @Override
    public void delete(Integer id) {
        LOGGER.info("Iniciando el proceso de eliminacion del paciente con ID: " + id);
        Connection connection = null;

        try {

            connection = AccesoADatos.getConnection();

            PreparedStatement psDelete = connection.prepareStatement(SQL_DELETE_PATIENT);
            psDelete.setInt(1, id);
            psDelete.execute();

            LOGGER.info("Paciente con ID " + id + " eliminado con exito.");

        } catch (Exception e) {
            LOGGER.error("Error al eliminar el paciente: " + e.getMessage());
            e.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (Exception e) {
                LOGGER.info("Error: " + e.getMessage());
                e.printStackTrace();
            }
        }

    }

    @Override
    public void update(Patient patient) {
        LOGGER.info("Iniciando el proceso de actualizacion del paciente: " + patient.toString());
        Connection connection = null;

        try {

            connection = AccesoADatos.getConnection();

            PreparedStatement psUpdate = connection.prepareStatement(SQL_UPDATE_PATIENT);
            psUpdate.setString(1, patient.getName());
            psUpdate.setString(2, patient.getLastname());
            psUpdate.setString(3, patient.getCardIdentity());
            psUpdate.setDate(4, java.sql.Date.valueOf(patient.getAdmissionDate()));
            psUpdate.setInt(5, patient.getId());
            psUpdate.execute();

            LOGGER.info("Paciente actualizado con exito: " + patient.toString());

        } catch (Exception e) {
            LOGGER.error("Error al actualizar el paciente: " + e.getMessage());
            e.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

    @Override
    public List<Patient> findAll() {
        LOGGER.info("Iniciando la busqueda de todos los paciente.");
        Connection connection = null;
        //Inicializamos la lista vacia de pacientes que vamos a devolver
        List<Patient> patientList = new ArrayList<>();
        Patient patient = null;

        try {

            connection = AccesoADatos.getConnection();

            PreparedStatement psSelectAll = connection.prepareStatement(SQL_SELECT_ALL_PATIENTS);
            ResultSet rs = psSelectAll.executeQuery();

            while (rs.next()) {
                patient = new Patient(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getDate(5).toLocalDate()
                );
                patientList.add(patient);
            }

            LOGGER.info("Busqueda completada. Se encontraron " + patientList.size() + " pacientes." + patientList.toString());

        } catch (Exception e) {
            LOGGER.error("Error al buscar los pacientes: " + e.getMessage());
            e.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return patientList;
    }
}
