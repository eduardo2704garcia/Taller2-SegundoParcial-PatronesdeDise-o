package Ejercicio2.composite;
import Ejercicio2.component.BusinessUnit;

import java.util.ArrayList;
import java.util.List;

public class CompositeUnit implements BusinessUnit {

    private String manager;
    private List<BusinessUnit> children = new ArrayList<>();

    public CompositeUnit(String manager) {
        this.manager = manager;
    }

    public void add(BusinessUnit unit) {
        children.add(unit);
    }

    public void remove(BusinessUnit unit) {
        children.remove(unit);
    }

    public List<BusinessUnit> getChildren() {
        return children;
    }

    @Override
    public int getEmployees() {
        return children.stream()
                .mapToInt(BusinessUnit::getEmployees)
                .sum();
    }

    @Override
    public double getGrossBenefits() {
        return children.stream()
                .mapToDouble(BusinessUnit::getGrossBenefits)
                .sum();
    }

    @Override
    public double getBuildingInvestment() {
        return children.stream()
                .mapToDouble(BusinessUnit::getBuildingInvestment)
                .sum();
    }

    @Override
    public double getWeeklyContracts() {
        return children.stream()
                .mapToDouble(BusinessUnit::getWeeklyContracts)
                .average()
                .orElse(0);
    }
}
