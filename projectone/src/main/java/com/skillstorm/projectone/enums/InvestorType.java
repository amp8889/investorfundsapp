package com.skillstorm.projectone.enums;

public enum InvestorType {
    RETAIL("Retail"),
    INSTITUTIONAL("Insitutional"),
    ACCREDITED("Accredited");
    
    

    private final String displayName;

    InvestorType(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

}