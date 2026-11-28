package at.htl.lending.dao;

import java.util.List;
import java.util.Optional;

public interface Dao<T> {
    List<T> findAll();
    Optional<T> findById(long id);
    T insert(T entity);
    Optional<T> update(T entity);
}