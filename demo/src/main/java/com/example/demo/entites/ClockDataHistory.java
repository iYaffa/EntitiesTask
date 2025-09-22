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
@Table(name = "clock_data_history")
public class ClockDataHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "clock_id", nullable = false)
    private int clock_id;

    @Column(name = "clock_data_id")
    private Long clock_data_id;

    @Column(name = "employee_id", nullable = false)
    private int employee_id;

    @Column(name = "transaction_symbol")
    private String transaction_symbol;

    @Column(name = "transaction_time")
    private LocalDateTime transaction_time;

    @Column(name = "transaction_date", nullable = false)
    private LocalDateTime transaction_date;

    @Column(name = "posted", nullable = false)
    private String posted;

    @Column(name = "created_by")
    private String created_by;

    @CreationTimestamp
    @Column(name = "created", nullable = false)
    private LocalDateTime created;

    @Column(name = "last_updated_by")
    private String last_updated_by;

    @UpdateTimestamp
    @Column(name = "last_updated")
    private LocalDateTime last_updated;

    @Version
    @Column(name = "version", nullable = false)
    private long version;

    @Column(name = "source")
    private String source;

    public ClockDataHistory() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getClockId() {
        return clock_id;
    }

    public void setClockId(int clock_id) {
        this.clock_id = clock_id;
    }

    public int getEmployeeId() {
        return employee_id;
    }

    public void setEmployeeId(int employee_id) {
        this.employee_id = employee_id;
    }

    public String getTransactionSymbol() {
        return transaction_symbol;
    }

    public void setTransactionSymbol(String transaction_symbol) {
        this.transaction_symbol = transaction_symbol;
    }

    public LocalDateTime getTransactionTime() {
        return transaction_time;
    }

    public void setTransactionTime(LocalDateTime transaction_time) {
        this.transaction_time = transaction_time;
    }

    public LocalDateTime getTransactionDate() {
        return transaction_date;
    }

    public void setTransactionDate(LocalDateTime transaction_date) {
        this.transaction_date = transaction_date;
    }

    public String getPosted() {
        return posted;
    }

    public void setPosted(String posted) {
        this.posted = posted;
    }

    public String getCreatedBy() {
        return created_by;
    }

    public void setCreatedBy(String created_by) {
        this.created_by = created_by;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public String getLastUpdatedBy() {
        return last_updated_by;
    }

    public void setLastUpdatedBy(String last_updated_by) {
        this.last_updated_by = last_updated_by;
    }

    public LocalDateTime getLastUpdated() {
        return last_updated;
    }

    public void setLastUpdated(LocalDateTime last_updated) {
        this.last_updated = last_updated;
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

    public Long getClockDataId() {
        return clock_data_id;
    }

    public void setClockDataId(Long clock_data_id) {
        this.clock_data_id = clock_data_id;
    }
}