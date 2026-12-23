package com.hortofruticola.backend;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnaliticaRepository extends JpaRepository<Analitica, Long> {
    List<Analitica> findByLoteId(Long loteId);
}