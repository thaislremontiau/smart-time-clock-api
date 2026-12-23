package api.dtos;

import java.util.Optional;

import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.br.CNPJ;
import org.hibernate.validator.constraints.br.CPF;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public class RegisterNewPersonDTO {

    private Long id;
    private String name;
    private String email;
    private String password;
    private String personId;
    private Optional<String> hourlyRate = Optional.empty();
    private Optional<String> dailyWorkHours = Optional.empty();
    private Optional<String> lunchHours = Optional.empty();
    private String abn;

    public RegisterNewPersonDTO() {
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

    public Optional<String> getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(Optional<String> hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public Optional<String> getDailyWorkHours() {
        return dailyWorkHours;
    }

    public void setDailyWorkHours(Optional<String> dailyWorkHours) {
        this.dailyWorkHours = dailyWorkHours;
    }

    public Optional<String> getLunchHours() {
        return lunchHours;
    }

    public void setLunchHours(Optional<String> lunchHours) {
        this.lunchHours = lunchHours;
    }

    @NotEmpty(message = "Abn cannot be empty.")
    @CNPJ(message = "Invalid Abn.")
    public String getAbn() {
        return abn;
    }

    public void setAbn(String abn) {
        this.abn = abn;
    }

    @Override
    public String toString() {
        return "FuncionarioDto [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password
                + ", personId="
                + personId
                + ", hourlyRate=" + hourlyRate + ", dailyWorkHours=" + dailyWorkHours + ", lunchHours="
                + lunchHours + ", abn=" + abn + "]";
    }
}
