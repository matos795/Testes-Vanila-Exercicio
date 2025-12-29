package tests.factory;

import entities.Financing;

public class FinancingFactory {

    public static Financing createEmptyFinancing() {
        return new Financing(0.0, 0.0, 0);
    }

    public static Financing createFinancing(double totalAmount, double income, int months) {
        return new Financing(totalAmount, income, months);
    }

    public static Financing createBasicFinancing() {
        return new Financing(100000.0, 2000.0, 80);
    }
}
