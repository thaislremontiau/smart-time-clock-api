package api.dtos;

import java.util.Optional;

public class TimeClockDTO {

    private Optional<Long> id = Optional.empty();
    private String date;
    private String type;
    private String description;
    private String address;
    private Long employeeId;
    private String location;

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public TimeClockDTO() {
    }

    public Optional<Long> getId() {
        return id;
    }

    public void setId(Optional<Long> id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public String toString() {
        return "Time Clock DTO [id=" + id + ", date=" + date + ", type=" + type + ", description=" + description
                + ", address=" + address + ", employeeId=" + employeeId + "]";
    }
}
