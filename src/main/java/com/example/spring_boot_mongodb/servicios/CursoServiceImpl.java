package com.example.spring_boot_mongodb.servicios;

import com.example.spring_boot_mongodb.modelo.daos.CursoRepository;
import com.example.spring_boot_mongodb.modelo.documents.Curso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoRepository dao;

    @Override
    public List<Curso> listar() {
        return dao.findAll();
    }

    @Override
    public void grabar(Curso curso) {
        dao.save(curso);
    }

    @Override
    public Curso buscar(String id) {
        return dao.findById(id).orElse(null);
    }

    @Override
    public void eliminar(String id) {
        dao.deleteById(id);
    }
}
