package com.umg.parcialb.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.umg.parcialb.dto.EstudianteDTO;
import com.umg.parcialb.service.EstudianteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {
    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public List<EstudianteDTO> obtenerEstudiantes(@RequestParam(required = false) Boolean estado) {
        if (estado == null) {
            return estudianteService.obtenerTodos();
        }
        return estudianteService.obtenerEstudiantesPorEstado(estado);
    }

    @GetMapping("/{id}")
    public EstudianteDTO obtenerPorId(@PathVariable Integer id) {
        return estudianteService.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<EstudianteDTO> crear(@Valid @RequestBody EstudianteDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estudianteService.guardar(dto));
    }

    @PutMapping("/{id}")
    public EstudianteDTO actualizar(@PathVariable Integer id, @Valid @RequestBody EstudianteDTO dto) {
        return estudianteService.actualizar(id, dto);
    }

    @PatchMapping("/{id}/anular")
    public EstudianteDTO anular(@PathVariable Integer id) {
        return estudianteService.anular(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        estudianteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
