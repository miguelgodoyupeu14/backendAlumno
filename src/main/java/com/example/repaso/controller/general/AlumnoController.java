package com.example.repaso.controller.general;

import com.example.repaso.dto.AlumnoDTO;
import com.example.repaso.service.service.AlumnoService;
import org.hibernate.service.spi.ServiceException;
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

import java.util.List;

@RestController
@RequestMapping("/api/v1/alumnos")
public class AlumnoController {
    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }
    @GetMapping
    public ResponseEntity<List<AlumnoDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(alumnoService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<AlumnoDTO> read(@PathVariable Long id) throws ServiceException {
    	AlumnoDTO alumnoDTIO = alumnoService.findById(id);
    	return ResponseEntity.ok(alumnoDTIO);
    }
    
    @PostMapping
    public ResponseEntity<AlumnoDTO> create(@RequestBody AlumnoDTO alumnoDTO) throws ServiceException {
        AlumnoDTO alumnoDTO1 = alumnoService.create(alumnoDTO);
        return new ResponseEntity<>(alumnoDTO1, HttpStatus.CREATED);
    }

    // PUT: actualizar un alumno
    @PutMapping("/{id}")
    public ResponseEntity<AlumnoDTO> update(@PathVariable Long id, @RequestBody AlumnoDTO alumnoDTO) throws ServiceException {
        AlumnoDTO alumnoDTO1 = alumnoService.update(id, alumnoDTO);
        return ResponseEntity.ok(alumnoDTO1);
    }

    // DELETE: eliminar un alumno
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        alumnoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
