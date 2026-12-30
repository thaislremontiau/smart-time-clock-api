package api.entities;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import api.enums.ProfileEnum;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "employee")
public class Employee implements java.io.Serializable {

    private static final long serialVersionUID = -5754246207015712518L;

    private Long id;
    private String name;
    private String email;
    private String password;
    private String employeeId;// personal identification number
    private BigDecimal hourlyRate;
    private Float hoursWorked;
    private Float hoursLunch;
    private ProfileEnum profile;
    private Instant createdAt;
    private Instant updatedAt;
    private Employer employer;
    private List<TimeClock> timeClock;

    public Employee() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @NotBlank(message = "Name cannot be empty.")
    @Size(min = 3, max = 200, message = "Name should contain between 3 and 200 characters.")
    @Column(name = "name_employee", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "email_employee", nullable = false)
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Column(name = "employee_id", nullable = false, unique = true)
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    @Column(name = "hourly_rate_employee", precision = 19, scale = 2)
    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    @Transient
    public Optional<BigDecimal> getHourlyRateOpt() {
        return Optional.ofNullable(hourlyRate);
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Column(name = "hours_worked_employee", nullable = true)
    public Float getHoursWorked() {
        return hoursWorked;
    }

    @Transient
    public Optional<Float> getHoursWorkedOpt() {
        return Optional.ofNullable(hoursWorked);
    }

    public void setHoursWorked(Float hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    @Column(name = "hours_lunch_employee", nullable = true)
    public Float getHoursLunch() {
        return hoursLunch;
    }

    @Transient
    public Optional<Float> getHoursLunchOpt() {
        return Optional.ofNullable(hoursLunch);
    }

    public void setHoursLunch(Float qtdHorasAlmoco) {
        this.hoursLunch = qtdHorasAlmoco;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "profile", nullable = false)
    public ProfileEnum getProfile() {
        return profile;
    }

    public void setProfile(ProfileEnum profile) {
        this.profile = profile;
    }

    @Column(name = "created_at_employee", nullable = false)
    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Column(name = "updated_at_employee", nullable = false)
    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Column(name = "password_employee", nullable = false)
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "employer_id")
    public Employer getEmployer() {
        return employer;
    }

    public void setEmployer(Employer employer) {
        this.employer = employer;
    }

    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    public List<TimeClock> getTimeClock() {
        return timeClock;
    }

    public void setTimeClock(List<TimeClock> timeClock) {
        this.timeClock = timeClock;
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = Instant.now();
    }

    @PrePersist
    public void prePersist() {
        final Instant atual = Instant.now();
        createdAt = atual;
        updatedAt = atual;
    }
}
