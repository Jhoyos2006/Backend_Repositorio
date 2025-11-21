package com.eam.JJO.JJH.y.DAA.service;

import com.eam.JJO.JJH.y.DAA.dto.EspacioDto;
import com.eam.JJO.JJH.y.DAA.exception.ResourceNotFoundException;
import com.eam.JJO.JJH.y.DAA.models.Espacio;
import com.eam.JJO.JJH.y.DAA.repository.EspacioRepository;
import com.eam.JJO.JJH.y.DAA.mapper.EspacioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EspacioService {

    @Autowired
    private EspacioRepository espacioRepository;

    @Autowired
    private EspacioMapper espacioMapper;

    public List<EspacioDto> getAllEspacios() {
        return espacioRepository.findAll().stream()
                .map(espacioMapper::toDto)
                .collect(Collectors.toList());
    }

    public EspacioDto getEspacioById(Long id) {
        Espacio espacio = espacioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Espacio no encontrado con ID: " + id));
        return espacioMapper.toDto(espacio);
    }

    public EspacioDto createEspacio(EspacioDto espacioDto) {
        if (espacioRepository.findByCodigo(espacioDto.getCodigo()).isPresent()) {
            throw new IllegalArgumentException("Código ya existe: " + espacioDto.getCodigo());
        }

        Espacio espacio = espacioMapper.toEntity(espacioDto);
        espacio = espacioRepository.save(espacio);
        return espacioMapper.toDto(espacio);
    }

    public EspacioDto updateEspacio(Long id, EspacioDto espacioDto) {
        Espacio espacio = espacioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Espacio no encontrado"));

        espacio.setNombre(espacioDto.getNombre());
        espacio.setDescripcion(espacioDto.getDescripcion());
        espacio.setStatus(Espacio.Status.valueOf(espacioDto.getStatus()));

        espacioRepository.save(espacio);
        return espacioMapper.toDto(espacio);
    }

    public void deleteEspacio(Long id) {
        if (!espacioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Espacio no encontrado");
        }
        espacioRepository.deleteById(id);
    }
}