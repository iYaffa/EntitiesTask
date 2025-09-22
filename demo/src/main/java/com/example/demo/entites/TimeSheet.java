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
import jakarta.persistence.Transient;
import jakarta.persistence.Version;

@Entity
@Table(name = "time_sheet")
public class TimeSheet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sheet_date", nullable = false)
    private LocalDateTime sheetDate;

    @Column(name = "employee_id", nullable = false)
    private Long employeeId;

    @Column(name = "start_time")
    private LocalDateTime startTime;

    @Column(name = "end_time")
    private LocalDateTime endTime;

    @Column(name = "break_end_time")
    private LocalDateTime breakEndTime;

    @Column(name = "break_start_time")
    private LocalDateTime breakStartTime;

    @Column(name = "comments", length = 500)
    private String comments;

    @Column(name = "description")
    private String description;

    @Column(name = "leave_hour")
    private Long leaveHour;

    @Column(name = "work_hour")
    private Long workHour;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @CreationTimestamp
    @Column(name = "created", nullable = false)
    private LocalDateTime created;

    @Column(name = "created_by")
    private String createdBy;

    @UpdateTimestamp
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    @Column(name = "last_updated_by")
    private String lastUpdatedBy;

    @Column(name = "break_hour", nullable = false)
    private Long breakHour;

    @Transient
    @Column(name = "record_status")
    private String recordStatus;

    @Column(name = "sick_leave_hour", nullable = false)
    private Long sickLeaveHour;

    @Column(name = "work_leave_hour", nullable = false)
    private Long workLeaveHour;

    // Default constructor
    public TimeSheet() {
    }

    // Constructor with required fields
    public TimeSheet(LocalDateTime sheetDate, Long employeeId, Long version,
            LocalDateTime created, Long breakHour, Long sickLeaveHour,
            Long workLeaveHour) {
        this.sheetDate = sheetDate;
        this.employeeId = employeeId;
        this.version = version;
        this.created = created;
        this.breakHour = breakHour;
        this.sickLeaveHour = sickLeaveHour;
        this.workLeaveHour = workLeaveHour;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getSheetDate() {
        return sheetDate;
    }

    public void setSheetDate(LocalDateTime sheetDate) {
        this.sheetDate = sheetDate;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public LocalDateTime getBreakEndTime() {
        return breakEndTime;
    }

    public void setBreakEndTime(LocalDateTime breakEndTime) {
        this.breakEndTime = breakEndTime;
    }

    public LocalDateTime getBreakStartTime() {
        return breakStartTime;
    }

    public void setBreakStartTime(LocalDateTime breakStartTime) {
        this.breakStartTime = breakStartTime;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getLeaveHour() {
        return leaveHour;
    }

    public void setLeaveHour(Long leaveHour) {
        this.leaveHour = leaveHour;
    }

    public Long getWorkHour() {
        return workHour;
    }

    public void setWorkHour(Long workHour) {
        this.workHour = workHour;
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

    public Long getBreakHour() {
        return breakHour;
    }

    public void setBreakHour(Long breakHour) {
        this.breakHour = breakHour;
    }

    public String getRecordStatus() {
        return recordStatus;
    }

    public void setRecordStatus(String recordStatus) {
        this.recordStatus = recordStatus;
    }

    public Long getSickLeaveHour() {
        return sickLeaveHour;
    }

    public void setSickLeaveHour(Long sickLeaveHour) {
        this.sickLeaveHour = sickLeaveHour;
    }

    public Long getWorkLeaveHour() {
        return workLeaveHour;
    }

    public void setWorkLeaveHour(Long workLeaveHour) {
        this.workLeaveHour = workLeaveHour;
    }

    @Override
    public String toString() {
        return "TimeSheet{" +
                "id=" + id +
                ", sheetDate=" + sheetDate +
                ", employeeId=" + employeeId +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", breakEndTime=" + breakEndTime +
                ", breakStartTime=" + breakStartTime +
                ", comments='" + comments + '\'' +
                ", description='" + description + '\'' +
                ", leaveHour=" + leaveHour +
                ", workHour=" + workHour +
                ", version=" + version +
                ", created=" + created +
                ", createdBy='" + createdBy + '\'' +
                ", lastUpdated=" + lastUpdated +
                ", lastUpdatedBy='" + lastUpdatedBy + '\'' +
                ", breakHour=" + breakHour +
                ", recordStatus='" + recordStatus + '\'' +
                ", sickLeaveHour=" + sickLeaveHour +
                ", workLeaveHour=" + workLeaveHour +
                '}';
    }
}