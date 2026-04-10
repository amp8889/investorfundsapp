package com.skillstorm.projectone.models;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.skillstorm.projectone.enums.AllocationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class Allocation {

    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "investor_id", nullable = false)
    @JsonBackReference("investor-allocations")
    private Investor investor;

    @ManyToOne
    @JoinColumn(name = "fund_id", nullable = false)
    @JsonBackReference("fund-allocations")
    private Fund fund;

    @Column
    @Positive
    @NumberFormat
    private double commitedCapital;

    @Column
    @Enumerated(EnumType.STRING)
    private AllocationStatus allocationStatus;

    @Column
    @DateTimeFormat
    private LocalDate allocationDate;

    @Column
    @DateTimeFormat
    private LocalTime updatedAt;

    @Transient
    private int investorId;

    @Transient
    private String investorEmail;

    @Transient
    private String fundName;

    public Allocation() {
    }

    public Allocation(int id, Investor investor, Fund fund, @NotBlank double commitedCapital,
            @NotBlank AllocationStatus allocationStatus, @NotBlank LocalDate allocationDate,
            @NotBlank LocalTime updatedAt) {
        this.id = id;
        this.investor = investor;
        this.fund = fund;
        this.commitedCapital = commitedCapital;
        this.allocationStatus = allocationStatus;
        this.allocationDate = allocationDate;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Investor getInvestor() {
        return investor;
    }

    public void setInvestor(Investor investor) {
        this.investor = investor;
    }

    public Fund getFund() {
        return fund;
    }

    public void setFund(Fund fund) {
        this.fund = fund;
    }

    public double getCommitedCapital() {
        return commitedCapital;
    }

    public void setCommitedCapital(double commitedCapital) {
        this.commitedCapital = commitedCapital;
    }

    public AllocationStatus getAllocationStatus() {
        return allocationStatus;
    }

    public void setAllocationStatus(AllocationStatus allocationStatus) {
        this.allocationStatus = allocationStatus;
    }

    public LocalDate getAllocationDate() {
        return allocationDate;
    }

    public void setAllocationDate(LocalDate allocationDate) {
        this.allocationDate = allocationDate;
    }

    public LocalTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getInvestorId() {
        return investorId;
    }

    public void setInvestorId(int investorId) {
        this.investorId = investorId;
    }

    public String getInvestorEmail() {
        return investorEmail;
    }

    public void setInvestorEmail(String investorEmail) {
        this.investorEmail = investorEmail;
    }

    public String getFundName() {
        return fundName;
    }

    public void setFundName(String fundName) {
        this.fundName = fundName;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + id;
        result = prime * result + ((investor == null) ? 0 : investor.hashCode());
        result = prime * result + ((fund == null) ? 0 : fund.hashCode());
        long temp;
        temp = Double.doubleToLongBits(commitedCapital);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        result = prime * result + ((allocationStatus == null) ? 0 : allocationStatus.hashCode());
        result = prime * result + ((allocationDate == null) ? 0 : allocationDate.hashCode());
        result = prime * result + ((updatedAt == null) ? 0 : updatedAt.hashCode());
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
        Allocation other = (Allocation) obj;
        if (id != other.id)
            return false;
        if (investor == null) {
            if (other.investor != null)
                return false;
        } else if (!investor.equals(other.investor))
            return false;
        if (fund == null) {
            if (other.fund != null)
                return false;
        } else if (!fund.equals(other.fund))
            return false;
        if (Double.doubleToLongBits(commitedCapital) != Double.doubleToLongBits(other.commitedCapital))
            return false;
        if (allocationStatus != other.allocationStatus)
            return false;
        if (allocationDate == null) {
            if (other.allocationDate != null)
                return false;
        } else if (!allocationDate.equals(other.allocationDate))
            return false;
        if (updatedAt == null) {
            if (other.updatedAt != null)
                return false;
        } else if (!updatedAt.equals(other.updatedAt))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Allocation [id=" + id + ", investor=" + investor + ", fund=" + fund + ", commitedCapital="
                + commitedCapital + ", allocationStatus=" + allocationStatus + ", allocationDate=" + allocationDate
                + ", updatedAt=" + updatedAt + "]";
    }

}
