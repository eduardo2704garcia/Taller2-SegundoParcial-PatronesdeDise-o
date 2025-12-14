package Ejercicio2.leaf;

import Ejercicio2.component.BusinessUnit;

public class SimpleUnit implements BusinessUnit {

    private String manager;
    private int employees;
    private double grossBenefits;
    private double buildingInvestment;
    private double weeklyContracts;

    public SimpleUnit(String manager, int employees,
                      double grossBenefits,
                      double buildingInvestment,
                      double weeklyContracts) {
        this.manager = manager;
        this.employees = employees;
        this.grossBenefits = grossBenefits;
        this.buildingInvestment = buildingInvestment;
        this.weeklyContracts = weeklyContracts;
    }

    @Override
    public int getEmployees() {
        return employees;
    }

    @Override
    public double getGrossBenefits() {
        return grossBenefits;
    }

    @Override
    public double getBuildingInvestment() {
        return buildingInvestment;
    }

    @Override
    public double getWeeklyContracts() {
        return weeklyContracts;
    }
}