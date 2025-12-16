package com.cibertec.t2.Actividad_2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.t2.Actividad_2.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
