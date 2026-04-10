package com.skillstorm.projectone.models;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.skillstorm.projectone.enums.FundStatus;
import com.skillstorm.projectone.enums.FundType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class Fund {


    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int fund_id;

    @Column
    @DateTimeFormat
    private LocalDateTime createdAt;

    @Column
    @NotBlank(message = "fundName must not be blank")
    private String fundName;

    @Column
    @Enumerated(EnumType.STRING)
    private FundType fundType;

    @Column
    @Positive(message = "Number must be positive")
    @NumberFormat
    private double targetCapital;

    @Column(name = "currency_code", columnDefinition = "CHAR(3)")
    private String currencyCode;

    @Column
    @Enumerated(EnumType.STRING)
    private FundStatus fundStatus;
    
    
    @OneToMany(mappedBy = "fund", cascade = CascadeType.ALL)
    @JsonManagedReference("fund-allocations")
    private List<Allocation> allocations;


    public Fund() {
    }


    public Fund(int fund_id, @NotBlank LocalDateTime createdAt, @NotBlank String fund_name, @NotBlank FundType fundType,
            @Positive double targetCapital, @NotBlank @Max(3) @Min(3) String currencyCode,
            @NotBlank FundStatus fundStatus, List<Allocation> allocations) {
        this.fund_id = fund_id;
        this.createdAt = createdAt;
        this.fundName = fund_name;
        this.fundType = fundType;
        this.targetCapital = targetCapital;
        this.currencyCode = currencyCode;
        this.fundStatus = fundStatus;
        this.allocations = allocations;
    }


    public int getFund_id() {
        return fund_id;
    }


    public void setFund_id(int fund_id) {
        this.fund_id = fund_id;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


    public String getFund_name() {
        return fundName;
    }


    public void setFund_name(String fund_name) {
        this.fundName = fund_name;
    }


    public FundType getFundType() {
        return fundType;
    }


    public void setFundType(FundType fundType) {
        this.fundType = fundType;
    }


    public double getTargetCapital() {
        return targetCapital;
    }


    public void setTargetCapital(double targetCapital) {
        this.targetCapital = targetCapital;
    }


    public String getCurrencyCode() {
        return currencyCode;
    }


    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }


    public FundStatus getFundStatus() {
        return fundStatus;
    }


    public void setFundStatus(FundStatus fundStatus) {
        this.fundStatus = fundStatus;
    }


    public List<Allocation> getAllocations() {
        return allocations;
    }


    public void setAllocations(List<Allocation> allocations) {
        this.allocations = allocations;
    }


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + fund_id;
        result = prime * result + ((createdAt == null) ? 0 : createdAt.hashCode());
        result = prime * result + ((fundName == null) ? 0 : fundName.hashCode());
        result = prime * result + ((fundType == null) ? 0 : fundType.hashCode());
        long temp;
        temp = Double.doubleToLongBits(targetCapital);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        result = prime * result + ((currencyCode == null) ? 0 : currencyCode.hashCode());
        result = prime * result + ((fundStatus == null) ? 0 : fundStatus.hashCode());
        result = prime * result + ((allocations == null) ? 0 : allocations.hashCode());
        return result;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Fund other = (Fund) obj;
        if (fund_id != other.fund_id)
            return false;
        if (createdAt == null) {
            if (other.createdAt != null)
                return false;
        } else if (!createdAt.equals(other.createdAt))
            return false;
        if (fundName == null) {
            if (other.fundName != null)
                return false;
        } else if (!fundName.equals(other.fundName))
            return false;
        if (fundType != other.fundType)
            return false;
        if (Double.doubleToLongBits(targetCapital) != Double.doubleToLongBits(other.targetCapital))
            return false;
        if (currencyCode == null) {
            if (other.currencyCode != null)
                return false;
        } else if (!currencyCode.equals(other.currencyCode))
            return false;
        if (fundStatus != other.fundStatus)
            return false;
        if (allocations == null) {
            if (other.allocations != null)
                return false;
        } else if (!allocations.equals(other.allocations))
            return false;
        return true;
    }


    @Override
    public String toString() {
        return "Fund [fund_id=" + fund_id + ", createdAt=" + createdAt + ", fundName=" + fundName + ", fundType="
                + fundType + ", targetCapital=" + targetCapital + ", currencyCode=" + currencyCode + ", fundStatus="
                + fundStatus + ", allocations=" + allocations + "]";
    }
















    
}
