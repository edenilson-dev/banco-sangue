
package com.bancosangue.controller;

import com.bancosangue.dto.EstatisticasResponse;
import com.bancosangue.service.EstatisticasService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class EstatisticaController {

 private final EstatisticasService service;

 public EstatisticaController(EstatisticasService service) {
   this.service = service;
 }

    @GetMapping("/estatisticas")
    public EstatisticasResponse estatisticas() {
        return service.gerar();
    }
}