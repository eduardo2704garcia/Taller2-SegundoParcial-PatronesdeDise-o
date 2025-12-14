package Ejercicio2.client;
import Ejercicio2.component.BusinessUnit;
import Ejercicio2.composite.CompositeUnit;
import Ejercicio2.leaf.SimpleUnit;

public class Company {

    public static void main(String[] args) {

        BusinessUnit sales =
                new SimpleUnit("Gerente Ventas", 20, 50000, 100000, 15);

        BusinessUnit marketing =
                new SimpleUnit("Gerente Marketing", 10, 30000, 50000, 8);

        CompositeUnit headquarters =
                new CompositeUnit("Gerente General");

        headquarters.add(sales);
        headquarters.add(marketing);

        System.out.println("Empleados totales: " + headquarters.getEmployees());
        System.out.println("Beneficios brutos: " + headquarters.getGrossBenefits());
        System.out.println("Inversión en edificios: " + headquarters.getBuildingInvestment());
        System.out.println("Contratos promedio por semana: " + headquarters.getWeeklyContracts());
    }
}
