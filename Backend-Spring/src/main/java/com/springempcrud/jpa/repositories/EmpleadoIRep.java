package com.springempcrud.jpa.repositories;

import com.springempcrud.jpa.model.EmpleadoBiblioteca;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpleadoIRep extends CrudRepository<EmpleadoBiblioteca, String> {
}
