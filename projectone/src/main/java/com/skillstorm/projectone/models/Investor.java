package com.skillstorm.projectone.models;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.skillstorm.projectone.enums.InvestorType;
import com.skillstorm.projectone.enums.RiskTolerance;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Positive;




@Entity
public class Investor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int investor_id;
    

    
    @OneToOne(mappedBy = "investor", cascade = CascadeType.ALL) //Add cascade maybe?
    @JsonBackReference
    private User user;

    @Enumerated(EnumType.STRING)
    @Column
    private InvestorType investor_type;
    
    @Column
    private String country;
    
    @Enumerated(EnumType.STRING)
    @Column
    private RiskTolerance risk_tolerance;
    
    @Column
    @Positive(message = "Total invested must be positive")
    private double total_invested;
    
    @Column
    @DateTimeFormat
    private LocalDateTime joinedWhen;



    @OneToMany(mappedBy = "investor", cascade = CascadeType.ALL)
    @JsonBackReference("investor-allocations")
    private List<Allocation> allocations;

    @Transient 
    private String userEmail;

    public Investor() {
    }

    public Investor(int investor_id, User user, InvestorType investor_type, String country,
            RiskTolerance risk_tolerance, @Positive double total_invested, LocalDateTime joinedWhen,
            List<Allocation> allocations, String userEmail) {
        this.investor_id = investor_id;
        this.user = user;
        this.investor_type = investor_type;
        this.country = country;
        this.risk_tolerance = risk_tolerance;
        this.total_invested = total_invested;
        this.joinedWhen = joinedWhen;
        this.allocations = allocations;
        this.userEmail = userEmail;
    }

    public int getInvestor_id() {
        return investor_id;
    }

    public void setInvestor_id(int investor_id) {
        this.investor_id = investor_id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public InvestorType getInvestor_type() {
        return investor_type;
    }

    public void setInvestor_type(InvestorType investor_type) {
        this.investor_type = investor_type;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public RiskTolerance getRisk_tolerance() {
        return risk_tolerance;
    }

    public void setRisk_tolerance(RiskTolerance risk_tolerance) {
        this.risk_tolerance = risk_tolerance;
    }

    public double getTotal_invested() {
        return total_invested;
    }

    public void setTotal_invested(double total_invested) {
        this.total_invested = total_invested;
    }

    public LocalDateTime getJoinedWhen() {
        return joinedWhen;
    }

    public void setJoinedWhen(LocalDateTime joinedWhen) {
        this.joinedWhen = joinedWhen;
    }

    public List<Allocation> getAllocations() {
        return allocations;
    }

    public void setAllocations(List<Allocation> allocations) {
        this.allocations = allocations;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + investor_id;
        result = prime * result + ((user == null) ? 0 : user.hashCode());
        result = prime * result + ((investor_type == null) ? 0 : investor_type.hashCode());
        result = prime * result + ((country == null) ? 0 : country.hashCode());
        result = prime * result + ((risk_tolerance == null) ? 0 : risk_tolerance.hashCode());
        long temp;
        temp = Double.doubleToLongBits(total_invested);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        result = prime * result + ((joinedWhen == null) ? 0 : joinedWhen.hashCode());
        result = prime * result + ((allocations == null) ? 0 : allocations.hashCode());
        result = prime * result + ((userEmail == null) ? 0 : userEmail.hashCode());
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
        Investor other = (Investor) obj;
        if (investor_id != other.investor_id)
            return false;
        if (user == null) {
            if (other.user != null)
                return false;
        } else if (!user.equals(other.user))
            return false;
        if (investor_type != other.investor_type)
            return false;
        if (country == null) {
            if (other.country != null)
                return false;
        } else if (!country.equals(other.country))
            return false;
        if (risk_tolerance != other.risk_tolerance)
            return false;
        if (Double.doubleToLongBits(total_invested) != Double.doubleToLongBits(other.total_invested))
            return false;
        if (joinedWhen == null) {
            if (other.joinedWhen != null)
                return false;
        } else if (!joinedWhen.equals(other.joinedWhen))
            return false;
        if (allocations == null) {
            if (other.allocations != null)
                return false;
        } else if (!allocations.equals(other.allocations))
            return false;
        if (userEmail == null) {
            if (other.userEmail != null)
                return false;
        } else if (!userEmail.equals(other.userEmail))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Investor [investor_id=" + investor_id + ", user=" + user + ", investor_type=" + investor_type
                + ", country=" + country + ", risk_tolerance=" + risk_tolerance + ", total_invested=" + total_invested
                + ", joinedWhen=" + joinedWhen + ", allocations=" + allocations + ", userEmail=" + userEmail + "]";
    }










    


}