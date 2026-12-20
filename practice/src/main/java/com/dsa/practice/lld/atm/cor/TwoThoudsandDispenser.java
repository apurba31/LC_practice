package com.dsa.practice.lld.atm.cor;

import com.dsa.practice.lld.atm.model.ATM;

public class TwoThoudsandDispenser implements CashDispenser{

    private CashDispenser nextDispenser;

    @Override
    public void setNextDispenser(CashDispenser nextDispenser) {
        this.nextDispenser = nextDispenser;
    }

    @Override
    public void canDispense(ATM atm, int amount) {
        if(amount >= 2000 && atm.getTwoThousandCount() > 0) {
            dispense(atm, amount);
        } else if(nextDispenser != null) {
            nextDispenser.canDispense(atm, amount);
        } else {
            System.out.println("Cannot dispense the requested amount.");
        }
    }

    @Override
    public void dispense(ATM atm, int amount) {
        int count = Math.min(amount / 2000, atm.getTwoThousandCount());
        if(count > 0) {
            atm.setTwoThousandCount(atm.getTwoThousandCount() - count);
            amount -= count * 2000;
            System.out.println("Dispensed " + count + " notes of 2000");
        }
        if(amount > 0 && nextDispenser != null) {
            nextDispenser.canDispense(atm, amount);
        } else if(amount > 0) {
            System.out.println("Cannot dispense the remaining amount: " + amount);
        }
    }
}
