package com.climalert.demo.job;

import com.climalert.demo.dto.WeatherApiResponse;
import com.climalert.demo.model.WeatherRecord;
import com.climalert.demo.repository.WeatherRecordRepository;
import com.climalert.demo.service.WeatherApiClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class MonitoreoClimaJob {

    private static final Logger log = LoggerFactory.getLogger(MonitoreoClimaJob.class);

    private final WeatherApiClient weatherApiClient;
    private final WeatherRecordRepository weatherRecordRepository;

    public MonitoreoClimaJob(WeatherApiClient weatherApiClient, WeatherRecordRepository weatherRecordRepository) {
        this.weatherApiClient = weatherApiClient;
        this.weatherRecordRepository = weatherRecordRepository;
    }

    @Scheduled(fixedRate = 10000)
    public void fetchAndStoreWeatherData() {
        log.info("Iniciando CronJob: Buscando alertas climaticas...");
        WeatherApiResponse response = weatherApiClient.encontrarClima();
        
        if (response != null && response.getActual() != null) {
            WeatherRecord record = new WeatherRecord(
                    response.getActual().getTemperatura(),
                    response.getActual().getHumedad(),
                    response.getActual().getCondition() != null ? response.getActual().getCondition().getCondicion() : "Null",
                    LocalDateTime.now()
            );
            weatherRecordRepository.save(record);
            log.info("El reporte climatico se guardó correctamente. Temperatura: {}°C, Humedad: {}%", record.getTemperatura(), record.getHumedad());
        } else {
            log.warn("No se pudo obtener el reporte climatico. Error en la API.");
        }
    }
}
