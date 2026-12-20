package com.dsa.practice.lld.atm.cor;

import com.dsa.practice.lld.atm.model.ATM;

public interface CashDispenser {
    void setNextDispenser(CashDispenser nextDispenser);
    void canDispense(ATM atm, int amount);
    void dispense(ATM atm, int amount);
}
