package com.eam.JJO.JJH.y.DAA.service;

import com.eam.JJO.JJH.y.DAA.dto.ReservaDto;
import com.eam.JJO.JJH.y.DAA.exception.ResourceNotFoundException;
import com.eam.JJO.JJH.y.DAA.models.Reserva;
import com.eam.JJO.JJH.y.DAA.repository.ReservaRepository;
import com.eam.JJO.JJH.y.DAA.mapper.ReservaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private ReservaMapper reservaMapper;

    public List<ReservaDto> getAllReservas() {
        return reservaRepository.findAll().stream()
                .map(reservaMapper::toDto)
                .collect(Collectors.toList());
    }

    public ReservaDto getReservaById(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada"));
        return reservaMapper.toDto(reserva);
    }

    public ReservaDto createReserva(ReservaDto reservaDto) {
        Reserva reserva = reservaMapper.toEntity(reservaDto);
        reserva.setEstado(Reserva.Estado.PENDIENTE);
        reserva = reservaRepository.save(reserva);
        return reservaMapper.toDto(reserva);
    }

    public ReservaDto updateReserva(Long id, ReservaDto reservaDto) {
        Reserva existing = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada"));


        if (reservaDto.getFechaInicio() != null) {
            existing.setFechaInicio(LocalDateTime.parse(reservaDto.getFechaInicio()));
        }
        if (reservaDto.getFechaFin() != null) {
            existing.setFechaFin(LocalDateTime.parse(reservaDto.getFechaFin()));
        }
        if (reservaDto.getMotivo() != null) {
            existing.setMotivo(reservaDto.getMotivo());
        }

        existing = reservaRepository.save(existing);
        return reservaMapper.toDto(existing);
    }

    public ReservaDto cancelReserva(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada"));
        reserva.setEstado(Reserva.Estado.CANCELADA);
        reserva = reservaRepository.save(reserva);
        return reservaMapper.toDto(reserva);
    }

    public void deleteReserva(Long id) {
        if (!reservaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reserva no encontrada");
        }
        reservaRepository.deleteById(id);
    }

    public List<ReservaDto> getReservasByUser(Long idUsuario) {
        return reservaRepository.findByUsuarioId(idUsuario).stream()
                .map(reservaMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<ReservaDto> getReservasByRecurso(Long idRecurso) {
        return reservaRepository.findByEspacioId(idRecurso).stream()
                .map(reservaMapper::toDto)
                .collect(Collectors.toList());
    }
}