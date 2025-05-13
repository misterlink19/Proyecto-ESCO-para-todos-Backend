package es.uah.acuario.escoparatodos.service.impl;

import es.uah.acuario.escoparatodos.model.Foro;
import es.uah.acuario.escoparatodos.service.LogService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class LogServiceImpl implements LogService {

    private static final String LOG_FILE = "logs/esco-app.log";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private void log(String level, String message) {
        String time = LocalDateTime.now().format(FORMATTER);
        String logLine = String.format("[%s] %s - %s", level.toUpperCase(), time, message);
        System.out.println(logLine);

        File dir = new File("logs");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            fw.write(logLine + System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void info(String message) {
        log("INFO", message);
    }
    @Override
    public void error(String message) {
        log("ERROR", message);
    }
    @Override
    public void chat(String user, Foro foro) {
        log("CHAT", String.format("Usuario \"%s\" participo en el foro \"%s\"", user, foro.getTitulo()));
    }
}
