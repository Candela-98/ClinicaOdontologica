package dao.impl;

import dao.AccesoADatos;
import dao.Idao;
import model.Dentist;
import org.apache.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DentistDaoH2 implements Idao<Dentist> {

    //Mediante el uso de Logger podemos generar logs de lo que va ocurriendo en la aplicacion
    private static final Logger LOGGER = Logger.getLogger(DentistDaoH2.class);
    private static final String SQL_INSERT_DENTIST = "INSERT INTO DENTISTS (LICENSE_NUMBER, NAME, LASTNAME) VALUES (?, ?, ?)";
    private static final String SQL_SELECT_DENTIST_BY_ID = "SELECT * FROM DENTISTS WHERE ID = ?";
    private static final String SQL_DELETE_DENTIST = "DELETE FROM DENTISTS WHERE ID = ?";
    private static final String SQL_UPDATE_DENTIST = "UPDATE DENTISTS SET LICENSE_NUMBER = ?, NAME = ?, LASTNAME = ? WHERE ID = ?";
    private static final String SQL_SELECT_ALL_DENTISTS = "SELECT * FROM DENTISTS";

    @Override
    public Dentist save(Dentist dentist) {
        Connection connection = null;

        try {

            LOGGER.info("Se inicia el proceso de guardado del odontologo: " + dentist.toString());
            // Simulacion de conexion a base de datos y guardado
            connection = AccesoADatos.getConnection();

            PreparedStatement psInsert = connection.prepareStatement(SQL_INSERT_DENTIST, Statement.RETURN_GENERATED_KEYS);
            psInsert.setInt(1, dentist.getLicenseNumber());
            psInsert.setString(2, dentist.getName());
            psInsert.setString(3, dentist.getLastname());
            psInsert.execute();

            //Mediante el getGeneratedKeys() obtenemos el ID que asigno
            // la base de datos al registro que acabamos de insertar
            ResultSet rs = psInsert.getGeneratedKeys();
            while (rs.next()) {
                dentist.setId(rs.getInt(1));
                LOGGER.info("Odontologo guardado con exito: " + dentist.getName() + " " + dentist.getLastname());
            }

        } catch (Exception e) {
            LOGGER.error("Error al guardar el odontologo: " + e.getMessage());
            e.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return dentist;
    }

    @Override
    public Dentist findById(Integer id){
        Connection connection = null;
        LOGGER.info("Iniciando la busqueda del odontologo con ID: " + id);
        //Creamos el objeto dentist que vamos a devolver
        //Es nula al principio ya que no sabemos si lo vamos a encontrar
        Dentist dentist = null;

        try{
            connection = AccesoADatos.getConnection();

            PreparedStatement psSelect = connection.prepareStatement(SQL_SELECT_DENTIST_BY_ID);
            psSelect.setInt(1, id);
            ResultSet rs = psSelect.executeQuery();

            while (rs.next()) {
                dentist = new Dentist(
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getString(3),
                        rs.getString(4)
                );
                LOGGER.info("Odontologo encontrado: " + dentist.toString());
            }

        } catch (Exception e) {
            LOGGER.error("Error al buscar el odontologo: " + e.getMessage());
            e.printStackTrace();
            return null;
        }finally {
            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return dentist;
    }

    @Override
    public void delete(Integer id) {

        LOGGER.info("Iniciando el proceso de eliminacion del odontologo con ID: " + id);
        Connection connection = null;

        try {

            connection = AccesoADatos.getConnection();

            PreparedStatement psDelete = connection.prepareStatement(SQL_DELETE_DENTIST);
            psDelete.setInt(1, id);
            psDelete.execute();

            LOGGER.info("Odontologo con ID " + id + " eliminado con exito.");

        } catch (Exception e) {
            LOGGER.error("Error al eliminar el odontologo: " + e.getMessage());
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
    public void update(Dentist dentist) {
        LOGGER.info("Iniciando el proceso de actualizacion del odontologo: " + dentist.toString());
        Connection connection = null;

        try {

            connection = AccesoADatos.getConnection();

            PreparedStatement psUpdate = connection.prepareStatement(SQL_UPDATE_DENTIST);
            psUpdate.setInt(1, dentist.getLicenseNumber());
            psUpdate.setString(2, dentist.getName());
            psUpdate.setString(3, dentist.getLastname());
            psUpdate.setInt(4, dentist.getId());
            psUpdate.execute();

            LOGGER.info("Odontologo actualizado con exito: " + dentist.toString());

        } catch (Exception e) {
            LOGGER.error("Error al actualizar el odontologo: " + e.getMessage());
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
    public List<Dentist> findAll() {

        LOGGER.info("Iniciando la busqueda de todos los odontologos.");
        Connection connection = null;
        //Inicializamos la lista vacia de odontologos que vamos a devolver
        List<Dentist> dentistList = new ArrayList<>();
        Dentist dentist = null;

        try {

            connection = AccesoADatos.getConnection();

            PreparedStatement psSelectAll = connection.prepareStatement(SQL_SELECT_ALL_DENTISTS);
            ResultSet rs = psSelectAll.executeQuery();

            while (rs.next()) {
                        dentist = new Dentist(
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getString(3),
                        rs.getString(4)
                );
                dentistList.add(dentist);
            }

            LOGGER.info("Busqueda completada. Los odontologos encontrados son: " + dentistList.toString());

        } catch (Exception e) {
            LOGGER.error("Error al buscar los odontologos: " + e.getMessage());
            e.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return dentistList;
    }
}
