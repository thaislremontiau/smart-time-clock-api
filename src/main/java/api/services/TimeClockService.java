package api.services;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import api.entities.TimeClock;

public interface TimeClockService {

    /**
     * find and return a paginated list of time clock entries for a specific
     * employee.
     * 
     * @param employeeId
     * @param pageRequest
     * @return Page<TimeClock>
     */
    Page<TimeClock> findByEmployeeId(Long employeeId, PageRequest pageRequest);

    /**
     * find and return a time clock entry by ID.
     * 
     * @param id
     * @return Optional<TimeClock>
     */
    Optional<TimeClock> findById(Long id);

    /**
     * Persists the time clock entry in the database.
     * 
     * @param timeClock
     * @return TimeClock
     */
    TimeClock persists(TimeClock timeClock);

    /**
     * remove the time clock entry from the database.
     * 
     * @param id
     */
    void remove(Long id);
}
