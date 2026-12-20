package com.dsa.practice.lld.atm.cor;

import com.dsa.practice.lld.atm.model.ATM;
import com.dsa.practice.lld.atm.cor.CashDispenser;

public class OneHundredDispenser implements CashDispenser {

    private CashDispenser nextDispenser;

    @Override
    public void setNextDispenser(CashDispenser nextDispenser) {
        this.nextDispenser = nextDispenser;
    }

    @Override
    public void canDispense(ATM atm, int amount) {
        if(amount >= 100 && atm.getOneHundredCount() > 0) {
            dispense(atm, amount);
        } else if(nextDispenser != null) {
            nextDispenser.canDispense(atm, amount);
        } else {
            System.out.println("Cannot dispense the requested amount.");
        }
    }

    @Override
    public void dispense(ATM atm, int amount) {
        int count = Math.min(amount / 100, atm.getOneHundredCount());
        if(count > 0) {
            atm.setOneHundredCount(atm.getOneHundredCount() - count);
            amount -= count * 100;
            System.out.println("Dispensed " + count + " notes of 100");
        }
        if(amount > 0 && nextDispenser != null) {
            nextDispenser.canDispense(atm, amount);
        } else if(amount > 0) {
            System.out.println("Cannot dispense the remaining amount: " + amount);
        }
    }

}
