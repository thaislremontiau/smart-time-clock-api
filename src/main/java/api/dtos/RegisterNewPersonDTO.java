
package api.dtos;

import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonProperty;

import api.validation.ValidABN;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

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

    @NotBlank(message = "Name cannot be empty.")
    @Size(min = 3, max = 200, message = "Name must contain between 3 and 200 characters.")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @NotBlank(message = "Email cannot be empty.")
    @Size(min = 5, max = 200, message = "Email must contain between 5 and 200 characters.")
    @Email(message = "Invalid email address.")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotBlank(message = "Password cannot be empty.")
    @Size(min = 8, max = 64, message = "Password must contain between 8 and 64 characters.")
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @NotBlank(message = "Identification cannot be empty.")
    @Pattern(regexp = "^[A-Za-z0-9]{3,20}$", message = "Identification must contain between 3 and 20 alphanumeric characters.")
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
        this.hourlyRate = hourlyRate != null
                ? hourlyRate
                : Optional.empty();
    }

    public Optional<String> getDailyWorkHours() {
        return dailyWorkHours;
    }

    public void setDailyWorkHours(Optional<String> dailyWorkHours) {
        this.dailyWorkHours = dailyWorkHours != null
                ? dailyWorkHours
                : Optional.empty();
    }

    public Optional<String> getLunchHours() {
        return lunchHours;
    }

    public void setLunchHours(Optional<String> lunchHours) {
        this.lunchHours = lunchHours != null
                ? lunchHours
                : Optional.empty();
    }

    @NotBlank(message = "ABN cannot be empty.")
    @ValidABN(message = "Invalid Australian Business Number.")
    public String getAbn() {
        return abn;
    }

    public void setAbn(String abn) {
        this.abn = abn;
    }

    @Override
    public String toString() {
        return "RegisterNewPersonDTO [id=" + id + "]";
    }
}
