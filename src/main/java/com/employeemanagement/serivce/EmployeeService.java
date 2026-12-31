package com.employeemanagement.serivce;

import com.employeemanagement.config.EmployeeModelMapper;
import com.employeemanagement.dto.EmployeeDTO;
import com.employeemanagement.entity.EmployeeEntity;
import com.employeemanagement.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.cglib.core.ReflectUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public List<EmployeeDTO> getEmployeeList(){
        List<EmployeeEntity> employeeEntityList = employeeRepository.findAll();
       return employeeEntityList.stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class))
                .collect(Collectors.toList());
    }
    public Optional<EmployeeDTO> getEmployeeById(Long id){
      // return modelMapper.map( employeeRepository.findById(id), EmployeeDTO.class);
       return employeeRepository.findById(id).map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class));
    }

    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO){
        EmployeeEntity toSaveEmployee = modelMapper.map(employeeDTO, EmployeeEntity.class);
       EmployeeEntity saveEmployeeEntity= employeeRepository.save(toSaveEmployee);
    return modelMapper.map(saveEmployeeEntity, EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployee(Long employeeId, EmployeeDTO employeeDTO){
       EmployeeEntity employeeEntity = modelMapper.map(employeeDTO, EmployeeEntity.class);
       employeeEntity.setId(employeeId);
      EmployeeEntity saveEmployeeEntity= employeeRepository.save(employeeEntity);
      return modelMapper.map(saveEmployeeEntity, EmployeeDTO.class);
    }

    public Boolean deleteEmployee(Long employeeId){
        boolean exists = employeeRepository.existsById(employeeId);
        if(!exists) return false;
        employeeRepository.deleteById(employeeId);
        return true;
    }

    public boolean isExistEmployeeById(Long employeeId){
        return employeeRepository.existsById(employeeId);
    }

    public EmployeeDTO updatePartialEmployeeById(Long employeeId, Map<String, Object> update){
        boolean exists = isExistEmployeeById(employeeId);
        if(!exists) return null;

        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).get();
         update.forEach((field, value) ->{
            Field updatedField = ReflectionUtils.findField(EmployeeEntity.class, field);
            updatedField.setAccessible(true);
            ReflectionUtils.setField(updatedField, employeeEntity, value);
                 });

         return modelMapper.map(employeeRepository.save(employeeEntity), EmployeeDTO.class);


    }
}
