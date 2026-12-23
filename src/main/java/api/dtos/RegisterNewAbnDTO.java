package api.dtos;

import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.br.CPF;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public class RegisterNewAbnDTO {

    private Long id;
    private String name;
    private String email;
    private String password;
    private String personId;
    private String companyName;
    private String abn;

    public RegisterNewAbnDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @NotEmpty(message = "Name cannot be empty.")
    @Length(min = 3, max = 200, message = "Name should contain between 3 and 200 characters.")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @NotEmpty(message = "Email cannot be empty.")
    @Length(min = 5, max = 200, message = "Email should contain between 5 and 200 characters.")
    @Email(message = "Email invalid.")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @NotEmpty(message = "Password cannot be empty.")
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @NotEmpty(message = "Identification cannot be empty.")
    @CPF(message = "Invalid Identification.")
    public String getPersonId() {
        return personId;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    @NotEmpty(message = "Company name cannot be empty.")
    @Length(min = 5, max = 200, message = "Company name should contain between 5 and 200 characters.")
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    @NotEmpty(message = "ABN cannot be empty.")
    @Length(min = 11, max = 14, message = "ABN should contain between 11 and 14 characters.")
    public String getAbn() {
        return abn;
    }

    public void setAbn(String abn) {
        this.abn = abn;
    }

    @Override
    public String toString() {
        return "CadastroPJDto [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password
                + ", personId=" + personId
                + ", companyName=" + companyName + ", abn=" + abn + "]";
    }
}
