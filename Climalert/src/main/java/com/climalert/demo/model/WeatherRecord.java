
package com.climalert.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class WeatherRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double temperatura;
    private int humedad;
    private String condicion;
    private LocalDateTime timestamp;

    public WeatherRecord() {
    }

    public WeatherRecord(double temperatura, int humedad, String condicion, LocalDateTime timestamp) {
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.condicion = condicion;
        this.timestamp = timestamp;
    }
}


