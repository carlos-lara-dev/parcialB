package com.umg.parcialb.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.umg.parcialb.dto.EstudianteDTO;
import com.umg.parcialb.entity.Estudiante;
import com.umg.parcialb.repository.EstudianteRepository;

@Service
public class EstudianteService {
    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public List<EstudianteDTO> obtenerTodos() {
        return estudianteRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<EstudianteDTO> obtenerEstudiantesPorEstado(Boolean estado) {
        return estudianteRepository.findByEstado(estado).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public EstudianteDTO obtenerPorId(Integer id) {
        return estudianteRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + id));
    }

    public EstudianteDTO guardar(EstudianteDTO dto) {
        return toDTO(estudianteRepository.save(toEntity(dto)));
    }

    public EstudianteDTO actualizar(Integer id, EstudianteDTO dto) {
        Estudiante entity = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + id));

        if (dto.getEstado() != null) {
            entity.setEstado(dto.getEstado());
        }
        entity.setNombre(dto.getNombre());
        entity.setApellido(dto.getApellido());
        entity.setEmail(dto.getEmail());
        entity.setCarrera(dto.getCarrera());

        return toDTO(estudianteRepository.save(entity));
    }

    public void eliminar(Integer id) {
        estudianteRepository.deleteById(id);
    }

    public EstudianteDTO anular(Integer id) {
        Estudiante entity = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + id));
        entity.setEstado(false);
        return toDTO(estudianteRepository.save(entity));
    }

    private EstudianteDTO toDTO(Estudiante entity) {
        return new EstudianteDTO(
                entity.getIdEstudiante(),
                entity.getEstado(),
                entity.getNombre(),
                entity.getApellido(),
                entity.getEmail(),
                entity.getCarrera());
    }

    private Estudiante toEntity(EstudianteDTO dto) {
        Estudiante entity = new Estudiante();
        if (dto.getEstado() != null) {
            entity.setEstado(dto.getEstado());
        }
        entity.setNombre(dto.getNombre());
        entity.setApellido(dto.getApellido());
        entity.setEmail(dto.getEmail());
        entity.setCarrera(dto.getCarrera());
        return entity;
    }
}
