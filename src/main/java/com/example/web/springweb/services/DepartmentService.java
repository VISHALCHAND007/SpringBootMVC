package com.example.web.springweb.services;

import com.example.web.springweb.dto.DepartmentDto;
import com.example.web.springweb.entities.DepartmentEntity;
import com.example.web.springweb.exceptions.DepartmentNotFoundException;
import com.example.web.springweb.repositories.DepartmentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    public DepartmentService(DepartmentRepository departmentRepository, ModelMapper modelMapper) {
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
    }

    public List<DepartmentDto> getAllDepartments() {
        List<DepartmentEntity> departmentEntities = departmentRepository.findAll();
        return departmentEntities.stream().map(
                departmentEntity -> modelMapper.map(departmentEntity, DepartmentDto.class)
        ).toList();
    }

    public DepartmentDto getDepartmentWithId(Long departmentId) {
        checkIfDepartmentExist(departmentId);

        DepartmentEntity departmentEntity = departmentRepository.findById(departmentId).orElse(null);
        if (departmentEntity == null)
            throw new NoSuchElementException("No department found with department id " + departmentId);

        return modelMapper.map(departmentEntity, DepartmentDto.class);
    }

    public DepartmentDto createDepartment(DepartmentDto departmentDto) {
        DepartmentEntity departmentEntity = departmentRepository.save(modelMapper.map(addCreatedAt(departmentDto), DepartmentEntity.class));
        return modelMapper.map(departmentEntity, DepartmentDto.class);
    }

    public DepartmentDto updateDepartment(Long departmentId, DepartmentDto departmentDto) {
        checkIfDepartmentExist(departmentId);

        DepartmentEntity departmentEntity = modelMapper.map(addCreatedAt(departmentDto), DepartmentEntity.class);
        departmentEntity.setId(departmentId);
        DepartmentEntity savedEmployeeEntity = departmentRepository.save(departmentEntity);
        return modelMapper.map(savedEmployeeEntity, DepartmentDto.class);
    }

    public DepartmentDto patchDepartment(Long departmentId, Map<String, Object> updates) {
        checkIfDepartmentExist(departmentId);

        DepartmentEntity departmentEntity = departmentRepository.findById(departmentId).orElse(null);
        if (departmentEntity == null)
            throw new NoSuchElementException("No department found with department id " + departmentId);

        updates.forEach((key, value) -> {
            Field field = ReflectionUtils.findField(DepartmentEntity.class, key);
            if (field != null) {
                field.setAccessible(true);
                ReflectionUtils.setField(field, departmentEntity, value);
            }
        });
        //entity is updated
        DepartmentEntity updateEntity = departmentRepository.save(departmentEntity);
        return modelMapper.map(updateEntity, DepartmentDto.class);
    }

    public boolean deleteDepartment(Long departmentId) {
        checkIfDepartmentExist(departmentId);

        departmentRepository.deleteById(departmentId);
        return true;
    }

    public DepartmentDto addCreatedAt(DepartmentDto departmentDto) {
        departmentDto.setCreatedAt(LocalDateTime.now());
        return departmentDto;
    }

    public void checkIfDepartmentExist(Long departmentId) {
        boolean exists = departmentRepository.existsById(departmentId);
        if (!exists) throw new DepartmentNotFoundException("No department found with department id " + departmentId);
    }
}
