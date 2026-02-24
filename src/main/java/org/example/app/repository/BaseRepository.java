package org.example.app.repository;

import java.util.List;
import java.util.Optional;

public interface BaseRepository<T> {

    T save(T employee);

    Optional<List<T>> getAll();

    Optional<T> getById(Long id);

    T update(T employee);

    boolean deleteById(Long id);
}
