package com.apps.quntitymeasurement;
 
import java.util.Scanner;
 
import com.apps.quntitymeasurement.Length.LengthUnit;
 
/**
 * Hello world!
 *
 */
public class QuantityMeasurementApp {
    // Inner class to represent Feet measurement
 
    // Length equality demonstration
    public static boolean demonstrateLengthEquality(Length length1, Length length2) {
        return length1.equals(length2);
    }
 
 
    //Helper method to read Length from user input
 
    private static Length readLength(Scanner scanner) {
        System.out.print("Enter length value: ");
        double value = scanner.nextDouble();
 
        System.out.print("Enter length unit (INCHES, FEET, YARDS, CENTIMETERS): ");
        String unitInput = scanner.next().toUpperCase();
        LengthUnit unit;
        try {
            unit = LengthUnit.valueOf(unitInput);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid length unit");
        }
 
        return new Length(value, unit);
 
    }
 
    public static void demonstrateLengthComparison(Scanner scanner) {
        Length length1 = readLength(scanner);
        Length length2 = readLength(scanner);
 
        System.out.println("Input: Quantity 1: " + length1.getValue() + " " + length1.getUnit().name().toLowerCase() +
                ", Quantity 2: " + length2.getValue() + " " + length2.getUnit().name().toLowerCase());
        System.out.println("\nOutput: Equal (" + demonstrateLengthEquality(length1, length2) + ")");
    }
 
    public static Length demonstrateLengthConversion(Scanner scanner) {
        System.out.print("Enter length value: ");
        double value = scanner.nextDouble();
 
        System.out.print("Enter length unit (INCHES, FEET, YARDS, CENTIMETERS): ");
        String fromUnitInput = scanner.next().toUpperCase();
        LengthUnit fromUnit;
        try {
            fromUnit = LengthUnit.valueOf(fromUnitInput);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid length unit");
        }
 
        System.out.print("Enter target length unit (INCHES, FEET, YARDS, CENTIMETERS): ");
        String toUnitInput = scanner.next().toUpperCase();
        LengthUnit toUnit;
        try {
            toUnit = LengthUnit.valueOf(toUnitInput);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid length unit");
        }
 
        Length tempLength = new Length(value, fromUnit);
        return tempLength.convertTo(toUnit);
    }
 //demonstrate addition of lengths
    public static void demonstrateLengthAddition(Scanner scanner) {
        Length length1 = readLength(scanner);
        Length length2 = readLength(scanner);
 
        Length sumLength = length1.add(length2);
        System.out.println("Input: Quantity 1: " + length1.getValue() + " " + length1.getUnit().name().toLowerCase() +
                ", Quantity 2: " + length2.getValue() + " " + length2.getUnit().name().toLowerCase());
        System.out.println("\nOutput: Sum: " + sumLength.getValue() + " " + sumLength.getUnit().name().toLowerCase());
    }
    public static Length demonstrateLengthAdditionWithTargetUnit(Scanner scanner) {
        Length length1 = readLength(scanner);
        Length length2 = readLength(scanner);

        System.out.print("Enter target length unit (INCHES, FEET, YARDS, CENTIMETERS): ");
        String unitInput = scanner.next().toUpperCase();
        LengthUnit unit;
        try {
            unit = LengthUnit.valueOf(unitInput);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid length unit");
        }
        LengthUnit targetUnit = unit; // Default target unit for addition result

        System.out.println("Input: Quantity 1: " + length1.getValue() + " " + length1.getUnit().name().toLowerCase() +
                ", Quantity 2: " + length2.getValue() + " " + length2.getUnit().name().toLowerCase());
        return length1.add(length2, targetUnit);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try (scanner) {
            //Demonstrate Length comparison
 
            // System.out.println("\nDemonstrating Length Comparison:");
            // demonstrateLengthComparison(scanner);
 
            //Demonstrate Length conversion
            // System.out.println("\nDemonstrating Length Conversion:");
            // Length convertedLength = demonstrateLengthConversion(scanner);
            // System.out.println("Converted Length: " + convertedLength.getValue() + " " + convertedLength.getUnit().name().toLowerCase());
            
            //Demonstrate Length addition
            System.out.println("\nDemonstrating Length Addition:");
            demonstrateLengthAddition(scanner);

            //Demonstrate Length addition with target unit
            System.out.println("\nDemonstrating Length Addition with Target Unit:");
            Length result = demonstrateLengthAdditionWithTargetUnit(scanner);
            System.out.println("Result: " + result.getValue() + " " + result.getUnit().name().toLowerCase());
        } finally {
            scanner.close();
        }
    }
}
 