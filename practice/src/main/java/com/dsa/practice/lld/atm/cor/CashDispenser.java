package com.dsa.practice.lld.atm.cor;

public interface CashDispenser {
    void setNextDispenser(CashDispenser nextDispenser);
    void canDispense(int amount);
    void dispense(int amount);
}
