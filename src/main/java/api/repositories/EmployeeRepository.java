package api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import api.entities.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Employee findByEmployeeId(String employeeId);

    Employee findByEmail(String email);

    Employee findByEmployeeIdOrEmail(String employeeId, String email);
}
