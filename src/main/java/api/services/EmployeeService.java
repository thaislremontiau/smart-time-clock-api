package api.services;

import java.util.Optional;

import api.entities.Employee;

public interface EmployeeService {

    /**
     * Persists the employee in database.
     * 
     * @param employee
     * @return Employee
     */
    Employee persists(Employee employee);

    /**
     * find and returns an employee given an employee ID.
     * 
     * @param employeeId
     * @return Optional<Employee>
     */
    Optional<Employee> findByEmployeeId(String employeeId);

    /**
     * find and returns an employee given an email.
     * 
     * @param email
     * @return Optional<Employee>
     */
    Optional<Employee> findByEmail(String email);

    /**
     * find and returns an employee given an ID.
     * 
     * @param id
     * @return Optional<Employee>
     */
    Optional<Employee> findById(Long id);

}
