package tests.entities;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import entities.Financing;
import tests.factory.FinancingFactory;

public class FinancingTests {

    @Test
    public void constructorShouldCreateObjectWhenCorrectData() {

        Financing financing = FinancingFactory.createBasicFinancing();
        
        Assertions.assertEquals(100000.0, financing.getTotalAmount());
        Assertions.assertEquals(2000.0, financing.getIncome());
        Assertions.assertEquals(80, financing.getMonths());
    }

    @Test
    public void constructorShouldThrowIllegalArgumentExceptionWhenIncorrectData() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Financing financing = FinancingFactory.createFinancing(100000.0, 2000.0, 20);
        });
    }

    @Test
    public void setTotalAmountShouldUpdateDataWhenValidData() {
        Financing financing = FinancingFactory.createBasicFinancing();
        financing.setTotalAmount(90000.0);
        Assertions.assertEquals(90000.0, financing.getTotalAmount());
    }

    @Test
    public void setTotalAmountShouldThrowIllegalArgumentExceptionWhenInvalidData() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Financing financing = FinancingFactory.createBasicFinancing();
            financing.setTotalAmount(110000.0);
        });
    }

    @Test
    public void setIncomeShouldUpdateDataWhenValidData() {
        Financing financing = FinancingFactory.createBasicFinancing();
        financing.setIncome(4000.0);
        Assertions.assertEquals(4000.0, financing.getIncome());
    }

    @Test
    public void setIncomeShouldThrowIllegalArgumentExceptionWhenInvalidData() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Financing financing = FinancingFactory.createBasicFinancing();
            financing.setIncome(1900.0);
        });
    }

    @Test
    public void setMonthsShouldUpdateDataWhenValidData() {
        Financing financing = FinancingFactory.createBasicFinancing();
        financing.setMonths(90);
        Assertions.assertEquals(90, financing.getMonths());
    }

    @Test
    public void setMonthsShouldThrowIllegalArgumentExceptionWhenInvalidData() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Financing financing = FinancingFactory.createBasicFinancing();
            financing.setMonths(70);
        });
    }

    @Test
    public void entryShouldCalculateCorrectly() {
        Financing financing = FinancingFactory.createBasicFinancing();

        Assertions.assertEquals(20000.0, financing.entry());
    }

    @Test
    public void quotaShouldCalculateCorrectly() {
        Financing financing = FinancingFactory.createBasicFinancing();

        Assertions.assertEquals(1000.0, financing.quota());
    }
}
