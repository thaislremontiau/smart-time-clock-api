package api.controllers;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.CompanyDTO;
import api.entities.Employer;
import api.response.Responsee;
import api.services.EmployerService;

@RestController
@RequestMapping("/api/employer")
@CrossOrigin(origins = "*")
public class EmployerController {

    private static final Logger log = LoggerFactory.getLogger(EmployerController.class);

    private final EmployerService employerService;

    public EmployerController(EmployerService employerService) {
        this.employerService = employerService;
    }

    /**
     * Return the company using the ABN.
     * 
     * @param abn
     * @return ResponseEntity<Response<CompanyDTO>>
     */
    @GetMapping(value = "/abn/{abn}")
    public ResponseEntity<Responsee<CompanyDTO>> findByAbn(@PathVariable("abn") String abn) {
        log.info("Searching for company by ABN: {}", abn);
        Responsee<CompanyDTO> response = new Responsee<CompanyDTO>();
        Optional<Employer> employer = employerService.findByAbn(abn);

        if (!employer.isPresent()) {
            log.info("Company not found for ABN: {}", abn);
            response.getErrors().add("Company not found for ABN " + abn);
            return ResponseEntity.badRequest().body(response);
        }

        response.setData(this.convertCompanyDTO(employer.get()));
        return ResponseEntity.ok(response);
    }

    /**
     * Popula um DTO com os dados de uma empresa.
     * 
     * @param employer
     * @return CompanyDTO
     */
    private CompanyDTO convertCompanyDTO(Employer employer) {
        CompanyDTO companyDTO = new CompanyDTO();
        companyDTO.setId(employer.getId());
        companyDTO.setAbn(employer.getAbn());
        companyDTO.setCompanyName(employer.getCompanyName());

        return companyDTO;
    }
}
