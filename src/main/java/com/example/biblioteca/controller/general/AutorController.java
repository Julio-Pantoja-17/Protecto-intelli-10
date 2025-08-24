package com.example.biblioteca.controller.general;

import com.example.biblioteca.controller.error.BusinessException;
import com.example.biblioteca.controller.error.ResourceNotFoundException;
import com.example.biblioteca.dto.AutorDTO;
import com.example.biblioteca.service.general.service.AutorService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Objects;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"api/v1/autor"})
public class AutorController {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(AutorController.class);
    private final AutorService autorService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        try {
            List<AutorDTO> cats = this.autorService.findAll();
            return !Objects.isNull(cats) && !cats.isEmpty() ? ResponseEntity.ok().body(cats) : ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.info("Error: " + String.valueOf(e));
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping({"/{id}"})
    public ResponseEntity<AutorDTO> obtenerPorId(@PathVariable Long id) {
        AutorDTO autor = (AutorDTO)this.autorService.findById(id).orElseThrow(() -> new ResourceNotFoundException("Autor con id " + id + " no existe"));
        return ResponseEntity.ok(autor);
    }

    @PostMapping
    public ResponseEntity<AutorDTO> crear(@RequestBody @Valid AutorDTO dto) {
        if (dto.getId() != null) {
            throw new BusinessException("No se permite crear con ID predefinido");
        } else {
            AutorDTO nueva = (AutorDTO)this.autorService.save(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
        }
    }

    @PutMapping({"/{id}"})
    public ResponseEntity<AutorDTO> actualizar(@PathVariable Long id, @RequestBody @Valid AutorDTO dto) {
        AutorDTO var10000 = (AutorDTO)this.autorService.findById(id).orElseThrow(() -> new ResourceNotFoundException("No se encontró el autor con id " + id));
        dto.setId(id);
        AutorDTO actualizado = (AutorDTO)this.autorService.update(dto);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping({"/{id}"})
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        AutorDTO autor = (AutorDTO)this.autorService.findById(id).orElseThrow(() -> new ResourceNotFoundException("No existe autor con id " + id));
        if ("I".equals(autor.getEstado())) {
            throw new BusinessException("El autor ya está inactiva");
        } else {
            this.autorService.deleteLogic(id);
            return ResponseEntity.ok("Autor desactivada correctamente");
        }
    }

    @Generated
    public AutorController(final AutorService autorService) {
        this.autorService = autorService;
    }
}
