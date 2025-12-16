package com.cibertec.t2.Actividad_2.service;

import java.util.List;

import com.cibertec.t2.Actividad_2.entity.Producto;

public interface ProductoService {
    List<Producto> listar();
    Producto guardar(Producto p);
    Producto buscarPorId(Long id);
    void eliminar(Long id);
}
