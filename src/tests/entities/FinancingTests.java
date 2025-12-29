package tests.entities;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import entities.Financing;
import tests.factory.FinancingFactory;

public class FinancingTests {

    @Test
    public void constructorShouldCreateObjectWhenCorrectData() {

        Financing financing = FinancingFactory.createFinancing(100000.0, 2000.0, 80);
        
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
        Financing financing = FinancingFactory.createFinancing(100000.0, 2000.0, 80);
        financing.setTotalAmount(90000.0);
        Assertions.assertEquals(90000.0, financing.getTotalAmount());
    }

    @Test
    public void setTotalAmountShouldThrowIllegalArgumentExceptionWhenInvalidData() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Financing financing = FinancingFactory.createFinancing(100000.0, 2000.0, 80);
            financing.setTotalAmount(110000.0);
        });
    }
}
