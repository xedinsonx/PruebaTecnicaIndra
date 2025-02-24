package com.example.RetoTecnicoRimac.Service;

import com.example.RetoTecnicoRimac.Dto.TipoCambioDTO;
import com.example.RetoTecnicoRimac.Model.TipoCambio;
import com.example.RetoTecnicoRimac.Repository.TipoCambioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TipoCambioService {
    @Autowired
    private TipoCambioRepository repository;

    public TipoCambioDTO realizarCambio(TipoCambioDTO dto) {
        TipoCambio tipoCambio = repository.findByMonedaOrigenAndMonedaDestino(dto.getMonedaOrigen(), dto.getMonedaDestino())
                .orElseThrow(() -> new RuntimeException("Tipo de cambio no encontrado"));
        BigDecimal montoConTipoCambio = dto.getMonto().multiply(tipoCambio.getTipoCambio());
        dto.setMontoConTipoCambio(montoConTipoCambio);
        dto.setTipoCambio(tipoCambio.getTipoCambio());
        return dto;
    }

    public TipoCambio registrarTipoCambio(TipoCambio tipoCambio) {
        return repository.save(tipoCambio);
    }

    public List<TipoCambio> obtenerTiposDeCambio() {
        return repository.findAll();
    }
}