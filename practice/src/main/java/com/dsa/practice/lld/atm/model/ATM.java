package com.dsa.practice.lld.atm.model;

public class ATM {

    private int twoThousandCount;
    private int fiveHundredCount;
    private int oneHundredCount;

    public ATM() {
    }

    public ATM(int twoThousandCount, int fiveHundredCount, int oneHundredCount) {
        this.twoThousandCount = twoThousandCount;
        this.fiveHundredCount = fiveHundredCount;
        this.oneHundredCount = oneHundredCount;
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
}
