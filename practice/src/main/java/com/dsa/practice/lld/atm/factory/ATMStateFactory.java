package com.dsa.practice.lld.atm.factory;

import com.dsa.practice.lld.atm.enums.ATMStatus;
import com.dsa.practice.lld.atm.service.ATMMachine;
import com.dsa.practice.lld.atm.state.AuthenticatedState;
import com.dsa.practice.lld.atm.state.ATMState;
import com.dsa.practice.lld.atm.state.CardInsertedState;
import com.dsa.practice.lld.atm.state.DispenseCashState;
import com.dsa.practice.lld.atm.state.IdleState;

public class ATMStateFactory {
    public static ATMState getState(ATMStatus status, ATMMachine atmMachine) {
        return switch (status) {
            case IDLE -> new IdleState(atmMachine);
            case CARD_INSERTED -> new CardInsertedState(atmMachine);
            case AUTHENTICATED -> new AuthenticatedState(atmMachine);
            case DISPENSE_CASH -> new DispenseCashState(atmMachine);
            default -> throw new IllegalArgumentException("Unknown ATM status: " + status);
        };
    }
}
