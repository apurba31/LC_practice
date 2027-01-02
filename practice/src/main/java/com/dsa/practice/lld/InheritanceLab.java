package com.dsa.practice.lld;

/**
 * Demonstrates how inheritance lets a payroll loop process different kinds of employees.
 * <p>{@link SalariedEmployee} and {@link HourlyEmployee} branch from {@link Employee},
 * illustrating hierarchical inheritance. {@link Manager} extends the salaried branch
 * by one level, illustrating multilevel inheritance.
 * <p>Trace a manager through {@link Employee#paySlip()}. The inherited method calls
 * the manager's override, which reuses the salary calculation through {@code super}.
 * All amounts use whole currency units.
 */
public class InheritanceLab {
    /**
     * Defines the common state and pay calculation contract for all employees.
     * An abstract class can initialize shared fields even though callers cannot instantiate it directly.
     */
    static abstract class Employee {
        /** Display name shared by all pay slip implementations. */
        private final String name;

        /**
         * Initializes the employee portion of a subclass instance.
         * @param name display name for the pay slip
         */
        Employee(String name) {
            this.name = name;
        }

        /**
         * Calculates pay according to the concrete employment arrangement.
         * @return earnings for the month
         */
        abstract int monthlyPay();

        /**
         * Formats a pay slip using the dynamically dispatched {@link #monthlyPay()}.
         * The {@code final} modifier keeps the format consistent across subclasses.
         * @return the employee name and calculated earnings
         */
        final String paySlip() {
            return name + " earns " + monthlyPay();
        }
    }

    /** Models an employee whose base pay stays fixed each month. */
    static class SalariedEmployee extends Employee {
        /** Fixed monthly base pay. */
        private final int salary;

        /**
         * Passes the name to the superclass and stores the base pay.
         * @param name employee name
         * @param salary monthly base pay
         */
        SalariedEmployee(String name, int salary) {
            super(name);
            this.salary = salary;
        }

        /**
         * Returns the fixed salary.
         * @return monthly base pay
         */
        @Override
        int monthlyPay() {
            return salary;
        }
    }

    /**
     * Specializes a salaried employee by adding a monthly bonus.
     * The constructor delegates initialization of both inherited values to its parent.
     */
    static class Manager extends SalariedEmployee {
        /** Amount added to the monthly salary. */
        private final int bonus;

        /**
         * Creates a manager with a separate bonus.
         * @param name manager name
         * @param salary monthly base pay
         * @param bonus additional monthly pay
         */
        Manager(String name, int salary, int bonus) {
            super(name, salary);
            this.bonus = bonus;
        }

        /**
         * Calls {@code super.monthlyPay()} to reuse the base calculation.
         * @return salary plus one bonus
         */
        @Override
        int monthlyPay() {
            return super.monthlyPay() + bonus;
        }
    }

    /** Calculates earnings from the hours worked during a single month. */
    static class HourlyEmployee extends Employee {
        /** Hours worked this month. */
        private final int hours;
        /** Pay per hour. */
        private final int rate;

        /**
         * Records the inputs to the hourly calculation.
         * @param name employee name
         * @param hours hours worked this month
         * @param rate pay per hour
         */
        HourlyEmployee(String name, int hours, int rate) {
            super(name);
            this.hours = hours;
            this.rate = rate;
        }

        /**
         * Multiplies hours by the hourly rate.
         * @return earnings for all recorded hours
         */
        @Override
        int monthlyPay() {
            return hours * rate;
        }
    }

    /**
     * Prints three pay slips through base class references and verifies the combined payroll.
     * @param args ignored
     * @throws AssertionError if the total differs from 12,800
     */
    public static void main(String[] args) {
        Employee[] team = {
            new SalariedEmployee("Mira", 4000),
            new Manager("Dev", 5000, 800),
            new HourlyEmployee("Lee", 100, 30)
        };

        int total = 0;
        for (Employee employee : team) {
            System.out.println(employee.paySlip());
            total += employee.monthlyPay();
        }
        if (total != 12800) {
            throw new AssertionError("Unexpected payroll " + total);
        }
    }
}
