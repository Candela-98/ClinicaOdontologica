package service;

import dao.Idao;
import model.Dentist;

import java.util.List;

public class DentistService {

    private Idao<Dentist> dentistDao;

    public DentistService(Idao<Dentist> dentistDao) {
        this.dentistDao = dentistDao;
    }

    public Dentist save(Dentist dentist) {
        return dentistDao.save(dentist);
    }

    public Dentist findById(Integer id) {
        return dentistDao.findById(id);
    }

    public void update(Dentist dentist) {
        dentistDao.update(dentist);
    }

    public void delete(Integer id) {
        dentistDao.delete(id);
    }

    public List<Dentist> findAll() {
        return dentistDao.findAll();
    }
}
