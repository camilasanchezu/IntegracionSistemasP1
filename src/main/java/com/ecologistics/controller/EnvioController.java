package com.ecologistics.controller;

import com.ecologistics.model.Envio;
import com.ecologistics.service.EnvioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/envios")
public class EnvioController {
    private static final Logger logger = LoggerFactory.getLogger(EnvioController.class);
    private final EnvioService service;

    public EnvioController(EnvioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Envio> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Envio> getById(@PathVariable String id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Envio> create(@RequestBody Envio envio) {
        Envio created = service.add(envio);
        logger.info("[INFO] Nuevo envio creado: {}", created.getId());
        return ResponseEntity.ok(created);
    }
}
