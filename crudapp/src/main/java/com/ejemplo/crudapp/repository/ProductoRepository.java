package com.ejemplo.crudapp.repository;

import com.ejemplo.crudapp.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}