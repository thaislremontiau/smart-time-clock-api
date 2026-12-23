package api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.smart_time_clock_api.entities.Employer;

public interface EmployerRepository extends JpaRepository<Employer, Long> {

    @Transactional(readOnly = true)
    Employer findByAbn(String abn);
}
