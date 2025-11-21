
package com.eam.JJO.JJH.y.DAA.service;

import com.eam.JJO.JJH.y.DAA.dto.RecursoDto;
import com.eam.JJO.JJH.y.DAA.exception.ResourceNotFoundException;
import com.eam.JJO.JJH.y.DAA.models.Recurso;
import com.eam.JJO.JJH.y.DAA.repository.RecursoRepository;
import com.eam.JJO.JJH.y.DAA.mapper.RecursoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecursoService {

    @Autowired
    private RecursoRepository recursoRepository;

    @Autowired
    private RecursoMapper recursoMapper;

    public List<RecursoDto> getAllRecursos() {
        return recursoRepository.findAll().stream()
                .map(recursoMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<RecursoDto> getRecursosByEspacio(Long idEspacio) {
        return recursoRepository.findByEspacioId(idEspacio).stream()
                .map(recursoMapper::toDto)
                .collect(Collectors.toList());
    }

    public RecursoDto getRecursoById(Long id) {
        Recurso recurso = recursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso no encontrado"));
        return recursoMapper.toDto(recurso);
    }

    public RecursoDto createRecurso(RecursoDto recursoDto) {
        Recurso recurso = recursoMapper.toEntity(recursoDto);
        recurso.setEstado(Recurso.Estado.valueOf(recursoDto.getEstado()));
        recurso = recursoRepository.save(recurso);
        return recursoMapper.toDto(recurso);
    }

    public RecursoDto updateRecurso(Long id, RecursoDto recursoDto) {
        Recurso existing = recursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso no encontrado"));


        existing.setNombre(recursoDto.getNombre());
        existing.setTipo(recursoDto.getTipo());
        if (recursoDto.getEstado() != null) {
            existing.setEstado(Recurso.Estado.valueOf(recursoDto.getEstado()));
        }
        existing.setUbicacion(recursoDto.getUbicacion());

        existing = recursoRepository.save(existing);
        return recursoMapper.toDto(existing);
    }


    public RecursoDto updateAvailability(Long id, Boolean disponible) {
        Recurso recurso = recursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso no encontrado"));

        if (disponible == null) {
            throw new IllegalArgumentException("El valor 'disponible' no puede ser nulo");
        }

        // Usa el enum Estado para controlar disponibilidad
        recurso.setEstado(disponible ? Recurso.Estado.DISPONIBLE : Recurso.Estado.MANTENIMIENTO);

        recurso = recursoRepository.save(recurso);
        return recursoMapper.toDto(recurso);
    }

    public void deleteRecurso(Long id) {
        if (!recursoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Recurso no encontrado");
        }
        recursoRepository.deleteById(id);
    }
}