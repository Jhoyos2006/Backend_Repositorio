package com.eam.JJO.JJH.y.DAA.service;

import com.eam.JJO.JJH.y.DAA.dto.PagoDto;
import com.eam.JJO.JJH.y.DAA.exception.ResourceNotFoundException;
import com.eam.JJO.JJH.y.DAA.models.Pago;
import com.eam.JJO.JJH.y.DAA.repository.PagoRepository;
import com.eam.JJO.JJH.y.DAA.mapper.PagoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private PagoMapper pagoMapper;

    public List<PagoDto> getAllPagos() {
        return pagoRepository.findAll().stream()
                .map(pagoMapper::toDto)
                .collect(Collectors.toList());
    }

    public PagoDto getPagoById(Long id) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado"));
        return pagoMapper.toDto(pago);
    }

    public PagoDto createPago(PagoDto pagoDto) {
        Pago pago = pagoMapper.toEntity(pagoDto);
        pago = pagoRepository.save(pago);
        return pagoMapper.toDto(pago);
    }

    public PagoDto updatePago(Long id, PagoDto pagoDto) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado"));


        if (pagoDto.getEstado() != null) {
            pago.setEstado(Pago.Estado.valueOf(pagoDto.getEstado()));
        }
        if (pagoDto.getReferencia() != null) {
            pago.setReferencia(pagoDto.getReferencia());
        }

        pagoRepository.save(pago);
        return pagoMapper.toDto(pago);
    }

    public void deletePago(Long id) {
        if (!pagoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Pago no encontrado");
        }
        pagoRepository.deleteById(id);
    }
}