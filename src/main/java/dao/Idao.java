package dao;

import java.util.List;

public interface Idao<T> {
    T save(T t);

    T findById(Integer id);

    void delete(Integer id);

    void update(T t);

    List<T> findAll();
}
