
package api.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import api.validation.ValidABN;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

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

    @NotBlank(message = "Company name cannot be empty.")
    @Size(min = 2, max = 200, message = "Company name must contain between 2 and 200 characters.")
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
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
        return "RegisterNewAbnDTO [id=" + id + "]";
    }
}
