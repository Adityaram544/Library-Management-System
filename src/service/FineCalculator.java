package service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FineCalculator {

    private double finePerDay;

    public FineCalculator() {
        finePerDay = 10;
    }

    public FineCalculator(double finePerDay) {
        this.finePerDay = finePerDay;
    }

    public double calculateFine(LocalDate dueDate,
                                LocalDate returnDate) {

        if(returnDate == null)
            return 0;

        if(!returnDate.isAfter(dueDate))
            return 0;

        long days =
                ChronoUnit.DAYS.between(dueDate, returnDate);

        return days * finePerDay;

    }

}