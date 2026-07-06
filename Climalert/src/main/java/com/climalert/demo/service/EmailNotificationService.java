package com.climalert.demo.service;

import com.climalert.demo.model.WeatherRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
public class EmailNotificationService {
    private static final Logger log = LoggerFactory.getLogger(EmailNotificationService.class);
    private final JavaMailSender mailSender;

    public EmailNotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // Lo envío a la consola para testear
    public void enviarReporteClimatico(WeatherRecord record) {
        log.info("Enviado reporte del clima al mail");
        
        SimpleMailMessage message = new SimpleMailMessage();
        message.setSubject("ALERTA CLIMÁTICA: Condiciones Extremas Detectadas");
        
        String text = String.format(
                "Se ha detectado una alerta climática.\n\n" +
                "Detalles del Clima:\n" +
                "- Temperatura: %.1f°C\n" +
                "- Humedad: %d%%\n" +
                "- Condiciones: %s\n" +
                "- Fecha y Hora del registro: %s\n\n" +
                "Sistema Automático Climalert.",
                record.getTemperatura(),
                record.getHumedad(),
                record.getCondicion(),
                record.getTimestamp().toString()
        );
        
        message.setText(text);
        message.setFrom("noreply@climalert.com");
        
        try {
            log.info("Data: {}", text);
            log.info("Reporte climatico enviado con exito");
        } catch (Exception e) {
            log.error("No se pudo enviar la alerta a: {}", e.getMessage(), e);
        }
    }
}
