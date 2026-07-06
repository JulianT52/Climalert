package com.climalert.demo.dto;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class WeatherApiResponse{
    @JsonProperty("current")
    private Actual actual;

    @Data
    public static class Actual {
        @JsonProperty("temp_c")
        private double temperatura;

        @JsonProperty("humidity")
        private int humedad;

        private Condicion condition;
    }
    @Data
    public static class Condicion {
        @JsonProperty("text")
        private String condicion;
    }
}