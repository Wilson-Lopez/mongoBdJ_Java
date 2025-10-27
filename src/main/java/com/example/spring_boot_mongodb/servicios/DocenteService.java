package com.example.spring_boot_mongodb.servicios;


import com.example.spring_boot_mongodb.modelo.documents.Docente;

import java.util.List;

public interface DocenteService {
    List<Docente> listar();
    void grabar(Docente docente);
    Docente buscar(String id);
    void eliminar(String id);
}
