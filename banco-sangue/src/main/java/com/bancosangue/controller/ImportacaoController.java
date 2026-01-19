package com.bancosangue.controller;

import com.bancosangue.service.ImportacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/importacao")
public class ImportacaoController {

    private final ImportacaoService service;

    public ImportacaoController(ImportacaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> importar(@RequestParam("file") MultipartFile file) throws Exception {
        service.importar(file.getInputStream());
        return ResponseEntity.ok("Importação realizada com sucesso");
    }
}