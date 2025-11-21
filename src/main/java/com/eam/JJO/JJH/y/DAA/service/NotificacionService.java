package com.eam.JJO.JJH.y.DAA.service;

import com.eam.JJO.JJH.y.DAA.dto.NotificacionDto;
import com.eam.JJO.JJH.y.DAA.exception.ResourceNotFoundException;
import com.eam.JJO.JJH.y.DAA.models.Notificacion;
import com.eam.JJO.JJH.y.DAA.repository.NotificacionRepository;
import com.eam.JJO.JJH.y.DAA.mapper.NotificacionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificacionService {

    @Autowired
    private NotificacionRepository notificacionRepository;

    @Autowired
    private NotificacionMapper notificacionMapper;

    public List<NotificacionDto> getAllNotifications() {
        return notificacionRepository.findAll().stream()
                .map(notificacionMapper::toDto)
                .collect(Collectors.toList());
    }

    public NotificacionDto getNotificationById(Long id) {
        Notificacion notificacion = notificacionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notificación no encontrada"));
        return notificacionMapper.toDto(notificacion);
    }

    public NotificacionDto createNotification(NotificacionDto notificacionDto) {
        Notificacion notificacion = notificacionMapper.toEntity(notificacionDto);
        notificacion = notificacionRepository.save(notificacion);
        return notificacionMapper.toDto(notificacion);
    }

    public NotificacionDto updateNotification(Long id, NotificacionDto notificacionDto) {
        if (!notificacionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Notificación no encontrada");
        }
        Notificacion notificacion = notificacionMapper.toEntity(notificacionDto);
        notificacion.setId(id);
        notificacion = notificacionRepository.save(notificacion);
        return notificacionMapper.toDto(notificacion);
    }

    public void deleteNotification(Long id) {
        if (!notificacionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Notificación no encontrada");
        }
        notificacionRepository.deleteById(id);
    }
}