package com.example.demo.entites;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "clock_terminal")
public class ClockTerminal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    @Column(name = "version")
    private Long version;

    @Column(name = "clock_discription", nullable = false)
    private String clockDescription;

    @CreationTimestamp
    @Column(name = "created")
    private LocalDateTime created;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "ip_address", nullable = false)
    private String ipAddress;

    @Column(name = "is_active", nullable = false, length = 1)
    private String isActive;

    @UpdateTimestamp
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    @Column(name = "last_updated_by")
    private String lastUpdatedBy;

    @Column(name = "password")
    private String password;

    @Column(name = "port", nullable = false)
    private Integer port;

    @Column(name = "clock_number", nullable = false)
    private Integer clockNumber;

    @Column(name = "last_record_collected", nullable = false)
    private LocalDateTime lastRecordCollected;

    // Default constructor
    public ClockTerminal() {
    }

    // Constructor with required fields
    public ClockTerminal(String clockDescription, String ipAddress, String isActive,
            Integer port, Integer clockNumber, LocalDateTime lastRecordCollected) {
        this.clockDescription = clockDescription;
        this.ipAddress = ipAddress;
        this.isActive = isActive;
        this.port = port;
        this.clockNumber = clockNumber;
        this.lastRecordCollected = lastRecordCollected;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public String getClockDescription() {
        return clockDescription;
    }

    public void setClockDescription(String clockDescription) {
        this.clockDescription = clockDescription;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getIsActive() {
        return isActive;
    }

    public void setIsActive(String isActive) {
        this.isActive = isActive;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(String lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public Integer getClockNumber() {
        return clockNumber;
    }

    public void setClockNumber(Integer clockNumber) {
        this.clockNumber = clockNumber;
    }

    public LocalDateTime getLastRecordCollected() {
        return lastRecordCollected;
    }

    public void setLastRecordCollected(LocalDateTime lastRecordCollected) {
        this.lastRecordCollected = lastRecordCollected;
    }

    @Override
    public String toString() {
        return "ClockTerminal{" +
                "id=" + id +
                ", version=" + version +
                ", clockDescription='" + clockDescription + '\'' +
                ", created=" + created +
                ", createdBy='" + createdBy + '\'' +
                ", ipAddress='" + ipAddress + '\'' +
                ", isActive='" + isActive + '\'' +
                ", lastUpdated=" + lastUpdated +
                ", lastUpdatedBy='" + lastUpdatedBy + '\'' +
                ", password='" + password + '\'' +
                ", port=" + port +
                ", clockNumber=" + clockNumber +
                ", lastRecordCollected=" + lastRecordCollected +
                '}';
    }
}