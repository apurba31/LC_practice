package com.dsa.practice.lld.atm.cor;

public class FiveHundredDispenser implements CashDispenser {

    private CashDispenser nextDispenser;

    @Override
    public void setNextDispenser(CashDispenser nextDispenser) {
        this.nextDispenser = nextDispenser;
    }

    @Override
    public void canDispense(ATM atm, int amount) {
        if(amount >= 500 && atm.getFiveHundredCount() > 0) {
            dispense(atm, amount);
        } else if(nextDispenser != null) {
            nextDispenser.canDispense(atm, amount);
        } else {
            System.out.println("Cannot dispense the requested amount.");
        }
    }

    @Override
    public void dispense(ATM atm, int amount) {
        int count = Math.min(amount / 500, atm.getFiveHundredCount());
        if(count > 0) {
            atm.setFiveHundredCount(atm.getFiveHundredCount() - count);
            amount -= count * 500;
            System.out.println("Dispensed " + count + " notes of 500");
        }
        if(amount > 0 && nextDispenser != null) {
            nextDispenser.canDispense(atm, amount);
        } else if(amount > 0) {
            System.out.println("Cannot dispense the remaining amount: " + amount);
        }
    }

    @Override
    public void canDispense(int amount) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'canDispense'");
    }

    @Override
    public void dispense(int amount) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispense'");
    }

}
