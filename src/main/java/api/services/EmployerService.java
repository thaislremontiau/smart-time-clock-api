package api.services;

import java.util.Optional;

import api.entities.Employer;

public interface EmployerService {

    Optional<Employer> findByAbn(String abn);

    Employer persists(Employer employer);
}
