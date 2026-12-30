package api.dtos;

import java.util.Optional;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class EmployeeDTO {

    private Long id;
    private String name;
    private String email;
    private Optional<String> password = Optional.empty();
    private Optional<String> hourlyRate = Optional.empty();
    private Optional<String> dailyWorkHours = Optional.empty();
    private Optional<String> lunchHours = Optional.empty();

    public EmployeeDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @NotBlank(message = "Name cannot be empty.")
    @Size(min = 3, max = 200, message = "Name should contain between 3 and 200 characters.")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @NotEmpty(message = "Email cannot be empty.")
    @Length(min = 5, max = 200, message = "Email must be between 5 and 200 characters.")
    @Email(message = "Invalid email address.")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Optional<String> getPassword() {
        return password;
    }

    public void setPassword(Optional<String> password) {
        this.password = password;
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

    @Override
    public String toString() {
        return "FuncionarioDto [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password
                + ", hourlyRate="
                + hourlyRate + ", dailyWorkHours=" + dailyWorkHours + ", lunchHours=" + lunchHours
                + "]";
    }

}
