package com.climalert.demo.job;

import com.climalert.demo.model.WeatherRecord;
import com.climalert.demo.repository.WeatherRecordRepository;
import com.climalert.demo.service.EmailNotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AlertasClimaticasJob {
    private static final Logger log = LoggerFactory.getLogger(AlertasClimaticasJob.class);
    private final WeatherRecordRepository weatherRecordRepository;
    private final EmailNotificationService emailNotificationService;

    public AlertasClimaticasJob(WeatherRecordRepository weatherRecordRepository, EmailNotificationService emailNotificationService) {
        this.weatherRecordRepository = weatherRecordRepository;
        this.emailNotificationService = emailNotificationService;
    }

    @Scheduled(fixedRate = 60000)
    public void evaluadorAlertas() {
        log.info("Evaluando condiciones climaticas...");
        
        Optional<WeatherRecord> ultimoReporteOpcional = weatherRecordRepository.findTopByOrderByTimestampDesc();
        
        if (ultimoReporteOpcional.isPresent()) {
            WeatherRecord ultimoReporte = ultimoReporteOpcional.get();
            log.info("Ultima alerta: Temperatura: {}°C, Humedad: {}%", ultimoReporte.getTemperatura(), ultimoReporte.getHumedad());
            
            if (ultimoReporte.getTemperatura() > 35.0 && ultimoReporte.getHumedad() > 60) {
                log.warn("ALERTA DE CLIMA CRITICA! Enviando alertas...");
                emailNotificationService.enviarReporteClimatico(ultimoReporte);
            } else {
                log.info("Condiciones climaticas estables");
            }
        } else {
            log.info("No se encontraron alertas climáticas");
        }
    }
}
