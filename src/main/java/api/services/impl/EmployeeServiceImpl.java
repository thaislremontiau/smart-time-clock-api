package api.services.impl;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import api.entities.Employee;
import api.repositories.EmployeeRepository;
import api.services.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee persists(Employee employee) {
        log.info("Persisting employee");
        return this.employeeRepository.save(employee);
    }

    public Optional<Employee> findByEmail(String email) {
        log.info("Searching employee by email: {}", email);
        return Optional.ofNullable(this.employeeRepository.findByEmail(email));
    }

    @Override
    public Optional<Employee> findById(Long id) {
        log.info("Searching employee by ID: {}", id);
        return this.employeeRepository.findById(id);
    }

    @Override
    public Optional<Employee> findByEmployeeId(String employeeId) {
        log.info("Searching employee by Personal Identification Number: {}", employeeId);
        return Optional.ofNullable(
                this.employeeRepository.findByEmployeeId(employeeId));
    }

}
