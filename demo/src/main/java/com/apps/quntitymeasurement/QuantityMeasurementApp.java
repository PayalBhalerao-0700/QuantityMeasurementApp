package com.apps.quntitymeasurement;

import java.util.Objects;
import java.util.Scanner;

/**
 * Hello world!
 *
 */

public class QuantityMeasurementApp {

    /**
     * Immutable value object representing a measurement in feet.
     */
    public static final class Feet {
        private final double value;

        public Feet(double value) {
            if (Double.isNaN(value) || Double.isInfinite(value)) {
                throw new IllegalArgumentException("Feet value must be a finite number.");
            }
            // Normalize -0.0 to 0.0
            this.value = (value == 0.0) ? 0.0 : value;
        }

        public double getValue() {
            return value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value);
        }

        @Override
        public String toString() {
            return value + " ft";
        }
    }

    /**
     * Reads a double value from user with validation.
     */
    private static Feet readFeet(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);

            // If next token isn't a number, consume it and prompt again
            if (!sc.hasNextDouble()) {
                String bad = sc.next();
                System.out.println("Invalid input '" + bad + "'. Please enter a numeric value (example: 1.0).");
                continue;
            }

            double value = sc.nextDouble();

            // Validate finite number
            if (Double.isNaN(value) || Double.isInfinite(value)) {
                System.out.println("Value must be a finite number. Try again.");
                continue;
            }

            return new Feet(value);
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("=== UC1: Feet Measurement Equality ===");

            Feet f1 = readFeet(sc, "Enter first value in feet: ");
            Feet f2 = readFeet(sc, "Enter second value in feet: ");

            boolean result = f1.equals(f2);

            System.out.println("-------------------------------------");
            System.out.println("Value 1: " + f1);
            System.out.println("Value 2: " + f2);
            System.out.println("Equal?  " + result);
        }
    }
}