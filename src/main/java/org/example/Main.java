package org.example;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println(
                    "Incorrect number of arguments. Please provide only an integer as \n" +
                    "an argument indicating the number of digits of Pi to be calculated.\n" +
                    "Example: ./PiCalc 1000");
            System.exit(0);
        }
        Chudnovsky piCalc = new Chudnovsky(Integer.parseInt(args[0]), true);
        long startTime = System.nanoTime();
        BigDecimal result = piCalc.compute();
        long elapsedNanos = System. nanoTime() - startTime;
        System.out.println("Result (Pi) : " + result.toPlainString());
        System.out.println("Calculation time : " + elapsedNanos / 1_000_000_000.0);
    }
}