package com.smart_time_clock_api.entities;

import java.time.Instant;

import com.smart_time_clock_api.enums.TypeEnum;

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
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "time_clock")
public class TimeClock {

    private Long id;
    private Instant date;
    private String description;
    private String location;
    private Instant createdAt;
    private Instant updatedAt;
    private TypeEnum type;
    private Employee employee;

    private static final long serialVersionUID = 6524560251526772839L;

    public TimeClock() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Column(name = "date_time_clock", nullable = false)
    public Instant getDate() {
        return date;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    @Column(name = "description_time_clock", nullable = true)
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Column(name = "location_time_clock", nullable = true)
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Column(name = "created_at_time_clock", nullable = false)
    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Column(name = "updated_at_time_clock", nullable = false)
    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "type_time_clock", nullable = false)
    public TypeEnum getType() {
        return type;
    }

    public void setType(TypeEnum type) {
        this.type = type;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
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

    @Override
    public String toString() {
        return "Time Clock [id=" + id + ", date=" + date + ", description=" + description + ", location=" + location
                + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", type=" + type
                + ", employee=" + employee + "]";
    }

}
