package api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import api.entities.Employer;

public interface EmployerRepository extends JpaRepository<Employer, Long> {

    @Transactional(readOnly = true)
    Employer findByAbn(String abn);
}
