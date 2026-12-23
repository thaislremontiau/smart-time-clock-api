package api.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.smart_time_clock_api.entities.TimeClock;

@Transactional(readOnly = true)
@jakarta.persistence.NamedQueries({
        @jakarta.persistence.NamedQuery(name = "TimeClockRepository.findByEmployeeId", query = "SELECT timeclock FROM TimeClock timeclock WHERE timeclock.employee.id = :employeeId") })
public interface TimeClockRepository extends JpaRepository<TimeClock, Long> {

    List<TimeClock> findByEmployeeId(@Param("id") Long id);

    Page<TimeClock> findByEmployeeId(@Param("id") Long id, Pageable pageable);

}
