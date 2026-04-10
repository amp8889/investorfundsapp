package com.skillstorm.projectone.enums;

public enum FundType {

    MUTUAL_FUND("Mutual Fund"),
    HEDGE_FUND("Hedge Fund"),
    ETF("Exchange Traded Fund"),
    PRIVATE_EQUITY("Private Equity");



    private final String displayName;

    FundType(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
