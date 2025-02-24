package com.example.RetoTecnicoRimac.Controller;

import com.example.RetoTecnicoRimac.Dto.TipoCambioDTO;
import com.example.RetoTecnicoRimac.Model.TipoCambio;
import com.example.RetoTecnicoRimac.Service.TipoCambioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TipoCambioController {
    @Autowired
    private TipoCambioService service;

    @PostMapping("/cambiar")
    public ResponseEntity<TipoCambioDTO> realizarCambio(@RequestBody TipoCambioDTO dto) {
        return ResponseEntity.ok(service.realizarCambio(dto));
    }

    @PostMapping("/registrar")
    public ResponseEntity<TipoCambio> registrarTipoCambio(@RequestBody TipoCambio tipoCambio) {
        return ResponseEntity.ok(service.registrarTipoCambio(tipoCambio));
    }

    @GetMapping("/todos")
    public ResponseEntity<List<TipoCambio>> obtenerTiposDeCambio() {
        return ResponseEntity.ok(service.obtenerTiposDeCambio());
    }
}