package com.dsa.practice.lld.atm.service;

import com.dsa.practice.lld.atm.model.ATM;
import com.dsa.practice.lld.atm.model.Card;
import com.dsa.practice.lld.atm.repository.ATMRepository;
import com.dsa.practice.lld.atm.factory.ATMStateFactory;
import com.dsa.practice.lld.atm.state.ATMState;

public class ATMMachine {
    private final ATM atm;
    private ATMState state;
    private final ATMRepository atmRepository;
    private Card currentCard;

    public ATMMachine(String atmId, ATMRepository atmRepository) {
        this.atmRepository = atmRepository;
        this.atm = atmRepository.getById(atmId)
                .orElseThrow(() -> new RuntimeException("ATM not found"));
        this.state = ATMStateFactory.getState(atm.getStatus(), this);
    }

}
