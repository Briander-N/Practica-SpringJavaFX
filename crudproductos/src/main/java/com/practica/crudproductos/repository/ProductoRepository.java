package com.practica.crudproductos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.practica.crudproductos.model.Producto;
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
