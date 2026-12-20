package com.dsa.practice.lld.atm.model;

import com.dsa.practice.lld.atm.enums.ATMStatus;

public class ATM {

    private int twoThousandCount;
    private int fiveHundredCount;
    private int oneHundredCount;

    private final String id;
    private ATMStatus status;


    public ATM(String id, int twoThousandCount, int fiveHundredCount, int oneHundredCount) {
        this.id = id;
        this.twoThousandCount = twoThousandCount;
        this.fiveHundredCount = fiveHundredCount;
        this.oneHundredCount = oneHundredCount;
        this.status = ATMStatus.IDLE;
    }

    public String getId() {
        return id;
    }

    public ATMStatus getStatus() {
        return status;
    }

    public int getTwoThousandCount() {
        return twoThousandCount;
    }

    public void setTwoThousandCount(int twoThousandCount) {
        this.twoThousandCount = twoThousandCount;
    }

    public int getFiveHundredCount() {
        return fiveHundredCount;
    }

    public void setFiveHundredCount(int fiveHundredCount) {
        this.fiveHundredCount = fiveHundredCount;
    }

    public int getOneHundredCount() {
        return oneHundredCount;
    }

    public void setOneHundredCount(int oneHundredCount) {
        this.oneHundredCount = oneHundredCount;
    }

    public void setStatus(ATMStatus status) {
        this.status = status;
    }
}
