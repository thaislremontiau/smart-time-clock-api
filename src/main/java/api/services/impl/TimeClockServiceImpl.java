package api.services.impl;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import api.entities.TimeClock;
import api.repositories.TimeClockRepository;
import api.services.TimeClockService;

@Service
public class TimeClockServiceImpl implements TimeClockService {

    private static final Logger log = LoggerFactory.getLogger(TimeClockServiceImpl.class);

    private final TimeClockRepository timeClockRepository;

    TimeClockServiceImpl(TimeClockRepository timeClockRepository) {
        this.timeClockRepository = timeClockRepository;
    }

    @Override
    public Page<TimeClock> findByEmployeeId(Long employeeId, PageRequest pageRequest) {
        log.info("Searching time clock entries for employee ID: {}", employeeId);
        return this.timeClockRepository.findByEmployeeId(employeeId, pageRequest);
    }

    @Override
    public Optional<TimeClock> findById(Long id) {
        log.info("Searching time clock by ID: {}", id);
        return this.timeClockRepository.findById(id);
    }

    @Override
    public TimeClock persists(TimeClock timeClock) {
        log.info("Persisting time clock: {}", timeClock);
        return this.timeClockRepository.save(timeClock);
    }

    @Override
    public void remove(Long id) {
        log.info("Removing time clock with ID {}", id);
        this.timeClockRepository.deleteById(id);
    }

}
