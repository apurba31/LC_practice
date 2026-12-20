package com.dsa.practice.lld.atm.repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.dsa.practice.lld.atm.enums.ATMStatus;
import com.dsa.practice.lld.atm.model.ATM;

public class ATMRepository {
    private final Map<String, ATM> atms = new HashMap<>();

    public void save(ATM atm) {
        atms.put(atm.getClass().getSimpleName(), atm);
    }

    public Optional<ATM> getById(String id) {
        return Optional.ofNullable(atms.get(id));
    }

    public void updateATMStatusById(String id, ATMStatus newStatus) {
        atms.get(id).setStatus(newStatus);
    }

}
