package com.skillstorm.projectone.models;


import org.hibernate.validator.constraints.Length;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.skillstorm.projectone.enums.UserRole;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "app_users")
public class User {

    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    @Enumerated(EnumType.STRING)
    @NotNull
    @Column
    private UserRole userRole; 
    
    @Column
    private String firstName;
    
    @Column
    private String lastName;
    
    @Column
    @Email
    @NotBlank
    private String userEmail;
    
    @Column
    @NotBlank
    @Length(min = 8)
    private String password; //Needs to be hashed somehow
    




    @OneToOne(cascade = {CascadeType.MERGE, CascadeType.REMOVE}, orphanRemoval = true)
    @JoinColumn(name = "investor_id", nullable = false)
    @JsonManagedReference
    private Investor investor;



public User(){

}



public User(int id, @NotNull UserRole userRole, String firstName, String lastName, @Email @NotBlank String userEmail,
        @NotBlank @Length(min = 8) String password, Investor investor) {
    this.id = id;
    this.userRole = userRole;
    this.firstName = firstName;
    this.lastName = lastName;
    this.userEmail = userEmail;
    this.password = password;
    this.investor = investor;
}



public int getId() {
    return id;
}



public void setId(int id) {
    this.id = id;
}



public UserRole getUserRole() {
    return userRole;
}



public void setUserRole(UserRole userRole) {
    this.userRole = userRole;
}



public String getFirstName() {
    return firstName;
}



public void setFirstName(String firstName) {
    this.firstName = firstName;
}



public String getLastName() {
    return lastName;
}



public void setLastName(String lastName) {
    this.lastName = lastName;
}



public String getUserEmail() {
    return userEmail;
}



public void setUserEmail(String userEmail) {
    this.userEmail = userEmail;
}



public String getPassword() {
    return password;
}



public void setPassword(String password) {
    this.password = password;
}



public Investor getInvestor() {
    return investor;
}



public void setInvestor(Investor investor) {
    this.investor = investor;
}



@Override
public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + id;
    result = prime * result + ((userRole == null) ? 0 : userRole.hashCode());
    result = prime * result + ((firstName == null) ? 0 : firstName.hashCode());
    result = prime * result + ((lastName == null) ? 0 : lastName.hashCode());
    result = prime * result + ((userEmail == null) ? 0 : userEmail.hashCode());
    result = prime * result + ((password == null) ? 0 : password.hashCode());
    result = prime * result + ((investor == null) ? 0 : investor.hashCode());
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
    User other = (User) obj;
    if (id != other.id)
        return false;
    if (userRole != other.userRole)
        return false;
    if (firstName == null) {
        if (other.firstName != null)
            return false;
    } else if (!firstName.equals(other.firstName))
        return false;
    if (lastName == null) {
        if (other.lastName != null)
            return false;
    } else if (!lastName.equals(other.lastName))
        return false;
    if (userEmail == null) {
        if (other.userEmail != null)
            return false;
    } else if (!userEmail.equals(other.userEmail))
        return false;
    if (password == null) {
        if (other.password != null)
            return false;
    } else if (!password.equals(other.password))
        return false;
    if (investor == null) {
        if (other.investor != null)
            return false;
    } else if (!investor.equals(other.investor))
        return false;
    return true;
}



@Override
public String toString() {
    return "User [id=" + id + ", userRole=" + userRole + ", firstName=" + firstName + ", lastName=" + lastName
            + ", userEmail=" + userEmail + ", password=" + password + ", investor=" + investor + "]";
}











}