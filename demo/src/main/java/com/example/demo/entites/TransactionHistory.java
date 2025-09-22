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
@Table(name = "transaction_history")
public class TransactionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @CreationTimestamp
    @Column(name = "created", nullable = false)
    private LocalDateTime created;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "dml_type", nullable = false)
    private String dmlType;

    @Column(name = "employee_id", nullable = false)
    private Integer employeeId;

    @UpdateTimestamp
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    @Column(name = "last_updated_by")
    private String lastUpdatedBy;

    @Column(name = "transaction_date", nullable = false)
    private LocalDateTime transactionDate;

    @Column(name = "transaction_symbol_new")
    private String transactionSymbolNew;

    @Column(name = "transaction_symbol_old")
    private String transactionSymbolOld;

    @Column(name = "transaction_time_new")
    private LocalDateTime transactionTimeNew;

    @Column(name = "transaction_time_old")
    private LocalDateTime transactionTimeOld;

    // Default constructor
    public TransactionHistory() {
    }

    // Constructor with required fields
    public TransactionHistory(Long version, LocalDateTime created, String dmlType,
            Integer employeeId, LocalDateTime transactionDate) {
        this.version = version;
        this.created = created;
        this.dmlType = dmlType;
        this.employeeId = employeeId;
        this.transactionDate = transactionDate;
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

    public String getDmlType() {
        return dmlType;
    }

    public void setDmlType(String dmlType) {
        this.dmlType = dmlType;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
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

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionSymbolNew() {
        return transactionSymbolNew;
    }

    public void setTransactionSymbolNew(String transactionSymbolNew) {
        this.transactionSymbolNew = transactionSymbolNew;
    }

    public String getTransactionSymbolOld() {
        return transactionSymbolOld;
    }

    public void setTransactionSymbolOld(String transactionSymbolOld) {
        this.transactionSymbolOld = transactionSymbolOld;
    }

    public LocalDateTime getTransactionTimeNew() {
        return transactionTimeNew;
    }

    public void setTransactionTimeNew(LocalDateTime transactionTimeNew) {
        this.transactionTimeNew = transactionTimeNew;
    }

    public LocalDateTime getTransactionTimeOld() {
        return transactionTimeOld;
    }

    public void setTransactionTimeOld(LocalDateTime transactionTimeOld) {
        this.transactionTimeOld = transactionTimeOld;
    }

    @Override
    public String toString() {
        return "TransactionHistory{" +
                "id=" + id +
                ", version=" + version +
                ", created=" + created +
                ", createdBy='" + createdBy + '\'' +
                ", dmlType='" + dmlType + '\'' +
                ", employeeId=" + employeeId +
                ", lastUpdated=" + lastUpdated +
                ", lastUpdatedBy='" + lastUpdatedBy + '\'' +
                ", transactionDate=" + transactionDate +
                ", transactionSymbolNew='" + transactionSymbolNew + '\'' +
                ", transactionSymbolOld='" + transactionSymbolOld + '\'' +
                ", transactionTimeNew=" + transactionTimeNew +
                ", transactionTimeOld=" + transactionTimeOld +
                '}';
    }
}