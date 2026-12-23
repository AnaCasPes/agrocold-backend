package com.hortofruticola.backend;

import java.time.Instant;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("lecturas")
public record Lectura(@Id String id, Long camaraId,
                      double temperatura, double humedad, Instant fecha) {}