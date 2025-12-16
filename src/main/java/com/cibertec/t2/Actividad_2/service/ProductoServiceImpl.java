package com.cibertec.t2.Actividad_2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cibertec.t2.Actividad_2.entity.Producto;
import com.cibertec.t2.Actividad_2.excepciones.ResourceNotFoundException;
import com.cibertec.t2.Actividad_2.repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository repo;

    public List<Producto> listar() {
        return repo.findAll();
    }

    public Producto guardar(Producto p) {
        return repo.save(p);
    }

    public Producto buscarPorId(Long id) {
        return repo.findById(id)
          .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
