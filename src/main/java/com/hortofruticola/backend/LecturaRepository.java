package com.hortofruticola.backend;

import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LecturaRepository extends MongoRepository<Lectura, String> {
    Optional<Lectura> findTopByCamaraIdOrderByFechaDesc(Long camaraId);
    List<Lectura> findByCamaraIdOrderByFechaAsc(Long camaraId);
}