package com.example.repaso.service.impl;

import com.example.repaso.controller.exceptions.ResourceNotFoundException;
import com.example.repaso.dto.AlumnoDTO;
import com.example.repaso.entity.Alumno;
import com.example.repaso.mappers.AlumnoMapper;
import com.example.repaso.repository.AlumnoRepository;
import com.example.repaso.service.service.AlumnoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlumnoServiceImpl implements AlumnoService {
    private final AlumnoRepository alumnoRepository;
    private final AlumnoMapper alumnoMapper;

    public AlumnoServiceImpl(AlumnoRepository alumnoRepository, AlumnoMapper alumnoMapper) {
        this.alumnoRepository = alumnoRepository;
        this.alumnoMapper = alumnoMapper;
    }

    @Override
    public AlumnoDTO create(AlumnoDTO alumnoDTO) throws ServiceException {
        try {
            Alumno alumno = alumnoMapper.toEntity(alumnoDTO);
            Alumno alumnoSaved = alumnoRepository.save(alumno);
            return alumnoMapper.toDTO(alumnoSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Alumno", e);
        }
    }

    @Override
    public AlumnoDTO update(Long id, AlumnoDTO alumnoDTO) throws ServiceException {
        try {
            Alumno alumno = alumnoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Alumno no encontrado"));

            // Actualizamos los campos del alumno con los valores del DTO
            alumno.setNombres(alumnoDTO.getNombres());
            alumno.setApellidos(alumnoDTO.getApellidos());
            alumno.setCorreo(alumnoDTO.getCorreo());

            Alumno alumnoUpdate = alumnoRepository.save(alumno);
            return alumnoMapper.toDTO(alumnoUpdate);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Alumno", e);
        }
    }

    @Override
    public AlumnoDTO findById(Long id) throws ServiceException {
        try {
            Alumno alumno = alumnoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Alumno no encontrado"));
            return alumnoMapper.toDTO(alumno);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el alumno con id " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!alumnoRepository.findById(id).isPresent()) {
                throw new ResourceNotFoundException("Alumno no encontrado");
            }
            alumnoRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el alumno con id " + id, e);
        }
    }

    @Override
    public List<AlumnoDTO> findAll() throws ServiceException {
        try {
            List<Alumno> alumnos = alumnoRepository.findAll();
            return alumnoMapper.toDTOs(alumnos);
        } catch (Exception e) {
            throw new ServiceException("Error al listar los alumnos", e);
        }
    }
}
