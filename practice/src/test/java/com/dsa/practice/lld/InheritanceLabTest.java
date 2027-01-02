package com.dsa.practice.lld;

import com.dsa.practice.lld.InheritanceLab.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InheritanceLabTest {
    @Test
    void salariedEmployeeReceivesFixedPay() {
        assertEquals(4000, new SalariedEmployee("Mira", 4000).monthlyPay());
    }

    @Test
    void managerAddsBonusToInheritedSalary() {
        Employee manager = new Manager("Dev", 5000, 800);
        assertEquals(5800, manager.monthlyPay());
        assertEquals("Dev earns 5800", manager.paySlip());
    }

    @Test
    void inheritedPaySlipUsesHourlyCalculation() {
        Employee employee = new HourlyEmployee("Lee", 12, 25);
        assertEquals("Lee earns 300", employee.paySlip());
    }
}
