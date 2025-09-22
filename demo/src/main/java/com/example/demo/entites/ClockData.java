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
@Table(name = "clock_data")
public class ClockData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "clock_id", nullable = false)
    private long clockId;

    @Column(name = "employee_id", nullable = false)
    private long employeeId;

    @Column(name = "transaction_symbol", nullable = false)
    private char transactionSymbol;

    @Column(name = "transaction_time", nullable = false)
    private LocalDateTime transactionTime;

    @Column(name = "transaction_date")
    private LocalDateTime transactionDate;

    @Column(name = "posted", nullable = false)
    private boolean posted;

    @Column(name = "created_by")
    private String createdBy;

    @CreationTimestamp
    @Column(name = "created")
    private LocalDateTime created;

    @Column(name = "last_updated_by")
    private String lastUpdatedBy;

    @UpdateTimestamp
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    @Version
    @Column(name = "version")
    private long version;

    @Column(name = "source", length = 5)
    private String source;

    public ClockData() {
    }

    public ClockData(long clockId, long employeeId, char transactionSymbol, LocalDateTime transactionTime,
            boolean posted, String createdBy, String source) {
        this.clockId = clockId;
        this.employeeId = employeeId;
        this.transactionSymbol = transactionSymbol;
        this.transactionTime = transactionTime;
        this.posted = posted;
        this.createdBy = createdBy;
        this.source = source;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getClockId() {
        return clockId;
    }

    public void setClockId(long clockId) {
        this.clockId = clockId;
    }

    public long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(long employeeId) {
        this.employeeId = employeeId;
    }

    public char getTransactionSymbol() {
        return transactionSymbol;
    }

    public void setTransactionSymbol(char transactionSymbol) {
        this.transactionSymbol = transactionSymbol;
    }

    public LocalDateTime getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(LocalDateTime transactionTime) {
        this.transactionTime = transactionTime;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public boolean isPosted() {
        return posted;
    }

    public void setPosted(boolean posted) {
        this.posted = posted;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public String getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(String lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public long getVersion() {
        return version;
    }

    public void setVersion(long version) {
        this.version = version;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
}