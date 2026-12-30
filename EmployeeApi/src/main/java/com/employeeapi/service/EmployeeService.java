package com.employeeapi.service;

import com.employeeapi.dto.EmployeeRequest;
import com.employeeapi.dto.EmployeeResponse;
import com.employeeapi.dto.PageResponse;
import com.employeeapi.entity.Employee;
import com.employeeapi.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repository;


    public PageResponse<EmployeeResponse> getAll(Pageable pageable) {
        Page<EmployeeResponse> page = repository.findAll(pageable).map(this::toResponse);
        return new PageResponse<>(page.getContent(), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }

    public EmployeeResponse create(EmployeeRequest request) {
        Employee employee = new Employee(null, request.getName(),
                request.getEmail(), request.getDepartment());
        return toResponse(repository.save(employee));
    }

    private EmployeeResponse toResponse(Employee e) {
        return new EmployeeResponse(e.getId(), e.getName(), e.getEmail(), e.getDepartment());
    }


}
