package api.services.impl;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import api.entities.Employer;
import api.repositories.EmployerRepository;
import api.services.EmployerService;

@Service
public class EmployerServiceImpl implements EmployerService {

    private static final Logger log = LoggerFactory.getLogger(EmployerServiceImpl.class);

    private final EmployerRepository employerRepository;

    EmployerServiceImpl(EmployerRepository employerRepository) {
        this.employerRepository = employerRepository;
    }

    @Override
    public Optional<Employer> findByAbn(String abn) {
        log.info("Finding employer by ABN: {}", abn);
        return Optional.ofNullable(employerRepository.findByAbn(abn));
    }

    @Override
    public Employer persists(Employer employer) {
        log.info("Persisting employer: {}", employer);
        return this.employerRepository.save(employer);
    }

}
