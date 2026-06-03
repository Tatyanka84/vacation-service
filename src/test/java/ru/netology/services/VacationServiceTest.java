package ru.netology.services;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class VacationServiceTest {
    @Test
    public void shouldCalculateVacationMonthsForFirstExample() {
        VacationService service = new VacationService();
        int actual = service.calculate(10_000, 3_000, 20_000);
        Assertions.assertEquals (4 , actual);
    }

@Test
public void shouldCalculateVacationMonthsForSecondExample(){
    VacationService service = new VacationService();
    int actual = service.calculate(100_000, 60_000, 150_000);
    Assertions.assertEquals (3, actual);
    }
}


