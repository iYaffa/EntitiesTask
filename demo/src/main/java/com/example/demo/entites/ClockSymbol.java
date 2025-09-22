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
@Table(name = "clock_symbol")
public class ClockSymbol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "clock_terminal_id", nullable = false)
    private Long clockTerminalId;

    @Column(name = "transaction_type", nullable = false)
    private String transactionType;

    @Column(name = "start_symbol", nullable = false)
    private String startSymbol;

    @Column(name = "clock_start_symbol", nullable = false)
    private String clockStartSymbol;

    @Column(name = "end_symbol", nullable = false)
    private String endSymbol;

    @Column(name = "clock_end_symbol", nullable = false)
    private String clockEndSymbol;

    @Column(name = "is_repeatable", length = 1)
    private String isRepeatable;

    @Version
    @Column(name = "version")
    private Long version;

    @CreationTimestamp
    @Column(name = "created")
    private LocalDateTime created;

    @Column(name = "created_by")
    private String createdBy;

    @UpdateTimestamp
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    @Column(name = "last_updated_by")
    private String lastUpdatedBy;

    public ClockSymbol() {
    }

    public ClockSymbol(Long clockTerminalId, String transactionType,
            String startSymbol, String clockStartSymbol,
            String endSymbol, String clockEndSymbol) {
        this.clockTerminalId = clockTerminalId;
        this.transactionType = transactionType;
        this.startSymbol = startSymbol;
        this.clockStartSymbol = clockStartSymbol;
        this.endSymbol = endSymbol;
        this.clockEndSymbol = clockEndSymbol;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClockTerminalId() {
        return clockTerminalId;
    }

    public void setClockTerminalId(Long clockTerminalId) {
        this.clockTerminalId = clockTerminalId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getStartSymbol() {
        return startSymbol;
    }

    public void setStartSymbol(String startSymbol) {
        this.startSymbol = startSymbol;
    }

    public String getClockStartSymbol() {
        return clockStartSymbol;
    }

    public void setClockStartSymbol(String clockStartSymbol) {
        this.clockStartSymbol = clockStartSymbol;
    }

    public String getEndSymbol() {
        return endSymbol;
    }

    public void setEndSymbol(String endSymbol) {
        this.endSymbol = endSymbol;
    }

    public String getClockEndSymbol() {
        return clockEndSymbol;
    }

    public void setClockEndSymbol(String clockEndSymbol) {
        this.clockEndSymbol = clockEndSymbol;
    }

    public String getIsRepeatable() {
        return isRepeatable;
    }

    public void setIsRepeatable(String isRepeatable) {
        this.isRepeatable = isRepeatable;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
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

    @Override
    public String toString() {
        return "ClockTransactionType{" +
                "id=" + id +
                ", clockTerminalId=" + clockTerminalId +
                ", transactionType='" + transactionType + '\'' +
                ", startSymbol='" + startSymbol + '\'' +
                ", clockStartSymbol='" + clockStartSymbol + '\'' +
                ", endSymbol='" + endSymbol + '\'' +
                ", clockEndSymbol='" + clockEndSymbol + '\'' +
                ", isRepeatable='" + isRepeatable + '\'' +
                ", version=" + version +
                ", created=" + created +
                ", createdBy='" + createdBy + '\'' +
                ", lastUpdated=" + lastUpdated +
                ", lastUpdatedBy='" + lastUpdatedBy + '\'' +
                '}';
    }
}