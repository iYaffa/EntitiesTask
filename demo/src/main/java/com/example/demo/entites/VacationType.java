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
@Table(name = "vacation_type")
public class VacationType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Column(name = "beginning_balance", nullable = false)
    private Integer beginningBalance;

    @Column(name = "calc_actual_hours_in_time_sheet", nullable = false)
    private Boolean calcActualHoursInTimeSheet;

    @Column(name = "calc_require_hours_in_time_sheet", nullable = false)
    private Boolean calcRequireHoursInTimeSheet;

    @CreationTimestamp
    @Column(name = "created", nullable = false)
    private LocalDateTime created;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "is_adjustable", nullable = false)
    private Boolean isAdjustable;

    @Column(name = "is_holiday_included")
    private String isHolidayIncluded;

    @UpdateTimestamp
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    @Column(name = "last_updated_by")
    private String lastUpdatedBy;

    @Column(name = "show_balance", nullable = false)
    private Boolean showBalance;

    @Column(name = "timesheet_color", nullable = false)
    private String timesheetColor;

    @Column(name = "vacation_type", nullable = false)
    private String vacationType;

    @Column(name = "company_id")
    private String companyId;

    // Default constructor
    public VacationType() {
    }

    // Constructor with required fields
    public VacationType(Long version, Integer beginningBalance, Boolean calcActualHoursInTimeSheet,
            Boolean calcRequireHoursInTimeSheet, LocalDateTime created, Boolean isAdjustable,
            Boolean showBalance, String timesheetColor, String vacationType) {
        this.version = version;
        this.beginningBalance = beginningBalance;
        this.calcActualHoursInTimeSheet = calcActualHoursInTimeSheet;
        this.calcRequireHoursInTimeSheet = calcRequireHoursInTimeSheet;
        this.created = created;
        this.isAdjustable = isAdjustable;
        this.showBalance = showBalance;
        this.timesheetColor = timesheetColor;
        this.vacationType = vacationType;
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

    public Integer getBeginningBalance() {
        return beginningBalance;
    }

    public void setBeginningBalance(Integer beginningBalance) {
        this.beginningBalance = beginningBalance;
    }

    public Boolean getCalcActualHoursInTimeSheet() {
        return calcActualHoursInTimeSheet;
    }

    public void setCalcActualHoursInTimeSheet(Boolean calcActualHoursInTimeSheet) {
        this.calcActualHoursInTimeSheet = calcActualHoursInTimeSheet;
    }

    public Boolean getCalcRequireHoursInTimeSheet() {
        return calcRequireHoursInTimeSheet;
    }

    public void setCalcRequireHoursInTimeSheet(Boolean calcRequireHoursInTimeSheet) {
        this.calcRequireHoursInTimeSheet = calcRequireHoursInTimeSheet;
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

    public Boolean getIsAdjustable() {
        return isAdjustable;
    }

    public void setIsAdjustable(Boolean isAdjustable) {
        this.isAdjustable = isAdjustable;
    }

    public String getIsHolidayIncluded() {
        return isHolidayIncluded;
    }

    public void setIsHolidayIncluded(String isHolidayIncluded) {
        this.isHolidayIncluded = isHolidayIncluded;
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

    public Boolean getShowBalance() {
        return showBalance;
    }

    public void setShowBalance(Boolean showBalance) {
        this.showBalance = showBalance;
    }

    public String getTimesheetColor() {
        return timesheetColor;
    }

    public void setTimesheetColor(String timesheetColor) {
        this.timesheetColor = timesheetColor;
    }

    public String getVacationType() {
        return vacationType;
    }

    public void setVacationType(String vacationType) {
        this.vacationType = vacationType;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    @Override
    public String toString() {
        return "VacationType{" +
                "id=" + id +
                ", version=" + version +
                ", beginningBalance=" + beginningBalance +
                ", calcActualHoursInTimeSheet=" + calcActualHoursInTimeSheet +
                ", calcRequireHoursInTimeSheet=" + calcRequireHoursInTimeSheet +
                ", created=" + created +
                ", createdBy='" + createdBy + '\'' +
                ", isAdjustable=" + isAdjustable +
                ", isHolidayIncluded='" + isHolidayIncluded + '\'' +
                ", lastUpdated=" + lastUpdated +
                ", lastUpdatedBy='" + lastUpdatedBy + '\'' +
                ", showBalance=" + showBalance +
                ", timesheetColor='" + timesheetColor + '\'' +
                ", vacationType='" + vacationType + '\'' +
                ", companyId='" + companyId + '\'' +
                '}';
    }
}