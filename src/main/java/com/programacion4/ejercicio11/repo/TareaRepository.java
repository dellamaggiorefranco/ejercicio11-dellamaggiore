package com.programacion4.ejercicio11.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import com.programacion4.ejercicio11.models.Tarea;

public interface TareaRepository extends PagingAndSortingRepository<Tarea, Long>, CrudRepository<Tarea, Long> {
}
