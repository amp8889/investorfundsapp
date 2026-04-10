package com.skillstorm.projectone.enums;

public enum FundStatus {

    OPEN("Open"),
    CLOSED("Closed"),
    LIQUIDATING("Liquidating");



    private final String displayName;

    FundStatus(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
