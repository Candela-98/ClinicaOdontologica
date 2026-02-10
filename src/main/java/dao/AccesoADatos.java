package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class AccesoADatos {

    public static String SQL_CREATE_TABLE_DENTIST = "DROP TABLE IF EXISTS DENTIST; " + "CREATE TABLE IF NOT EXISTS DENTISTS " +
            "(ID INT PRIMARY KEY AUTO_INCREMENT, " +
            "LICENSE_NUMBER INT NOT NULL, " +
            "NAME VARCHAR(100) NOT NULL, " +
            "LASTNAME VARCHAR(100) NOT NULL)";

    public static String SQL_CREATE_TABLE_PATIENT = "DROP TABLE IF EXISTS PATIENTS; " + "CREATE TABLE IF NOT EXISTS PATIENTS " +
            "(ID INT PRIMARY KEY AUTO_INCREMENT, " +
            "NAME VARCHAR(100) NOT NULL, " +
            "LASTNAME VARCHAR(100) NOT NULL, " +
            "CARD_IDENTITY VARCHAR(100) NOT NULL, " +
            "DATE_OF_ADMISSION DATE NOT NULL)";





    public static Connection getConnection() throws Exception{
        Class.forName("org.h2.Driver");
        return DriverManager.getConnection("jdbc:h2:~/ClinicaOdontologicaMaven");
    }

    public static void CreateTables() {
        Connection connection = null;

        try {

            connection = getConnection();
            Statement statement = connection.createStatement();
            statement.execute(SQL_CREATE_TABLE_DENTIST);
            statement.execute(SQL_CREATE_TABLE_PATIENT);

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
