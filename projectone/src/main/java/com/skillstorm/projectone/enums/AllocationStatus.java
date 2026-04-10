package com.skillstorm.projectone.enums;

public enum AllocationStatus {
    PENDING("Pending"),
    ACTIVE("Active"),
    REDEEMED("Redeemed");



    private final String displayName;

    AllocationStatus(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
