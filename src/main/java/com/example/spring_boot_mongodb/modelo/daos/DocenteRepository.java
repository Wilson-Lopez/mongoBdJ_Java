package com.example.spring_boot_mongodb.modelo.daos;

import com.example.spring_boot_mongodb.modelo.documents.Docente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DocenteRepository extends MongoRepository<Docente, String> {
}
