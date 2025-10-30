package com.ecologistics.service;

import com.ecologistics.model.Envio;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EnvioService {
    private static final Logger logger = LoggerFactory.getLogger(EnvioService.class);
    private final List<Envio> envios = new ArrayList<>();

    @PostConstruct
    public void init() {
        // Try to load envios.csv from project root, otherwise load from classpath
        Path p = Path.of("envios.csv");
        try (Reader in = Files.exists(p) ? new FileReader(p.toFile()) : new InputStreamReader(getClass().getResourceAsStream("/envios.csv"))) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT
                    .withFirstRecordAsHeader()
                    .parse(in);
            int count = 0;
            for (CSVRecord r : records) {
                String id = r.get("id_envio").trim();
                String cliente = r.get("cliente").trim();
                String direccion = r.get("direccion").trim();
                String estado = r.get("estado").trim();
                envios.add(new Envio(id, cliente, direccion, estado));
                count++;
            }
            logger.info("[INFO] Archivo cargado con {} registros.", count);
            logger.info("[INFO] Datos transformados a formato JSON.");
        } catch (Exception e) {
            logger.warn("Could not read envios.csv from filesystem or classpath: {}", e.getMessage());
        }
    }

    public List<Envio> list() { return envios; }

    public Optional<Envio> getById(String id) {
        return envios.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    public Envio add(Envio envio) {
        envios.add(envio);
        return envio;
    }
}
