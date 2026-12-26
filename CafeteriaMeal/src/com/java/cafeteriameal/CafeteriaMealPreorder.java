package com.java.cafeteriameal;

import java.util.List;

public class CafeteriaMealPreorder {

    record Line(int quantity, int unitCents) {
    }

    record Price(long gross, long discount, long payable) {
    }

    public static Price priceOrder(List<Line> lines) {

        long gross = 0;
        long discount = 0;

        for (Line line : lines) {

            if (line.quantity() <= 0 || line.unitCents() < 0) {
                throw new IllegalArgumentException("Invalid input");
            }

            gross = gross + (long) line.quantity() * line.unitCents();
        }

        if (gross >= 1000) {
            discount = gross / 10;
        }

        long payable = gross - discount;

        return new Price(gross, discount, payable);
    }

    public static void main(String[] args) {

        Price price = priceOrder(List.of(
                new Line(2, 3000),
                new Line(1, 4100)
        ));

        System.out.println(price);
    }
}