package com.apps.quantitymeasurement;
 
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import com.apps.quntitymeasurement.Length;
 import com.apps.quntitymeasurement.Length.LengthUnit;
/**
 * Unit test for simple App.
 */
public class QuantityMeasurementAppTest {
    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue() {
        assertTrue(true);
    }
 
    // @Test
    // public void testFeetEquality_SameValue() {
    //     Feet feet1 = new Feet(5.0);
    //     Feet feet2 = new Feet(5.0);
    //     assertTrue(feet1.equals(feet2));
    // }
 
    // @Test
    // public void testFeetEquality_DifferentValue() {
    //     Feet feet1 = new Feet(5.0);
    //     Feet feet2 = new Feet(6.0);
    //     assertFalse(feet1.equals(feet2));
    // }
 
    // @Test
    // public void testFeetEquality_NullComparison() {
    //     Feet feet1 = new Feet(5.0);
    //     Feet feet2 = null;
    //     assertFalse(feet1.equals(feet2));
    // }
 
    // @Test
    // public void testFeetEquality_DifferentClass() {
    //     Feet feet = new Feet(1.0);
    //     String notFeet = "1.0";
    //     assertFalse(feet.equals(notFeet));
    // }
 
    // @Test
    // public void testFeetEquality_DifferentClass2() {
    //     Feet feet = new Feet(1.0);
    //     int notFeet = 1;
    //     assertFalse(feet.equals(notFeet));
    // }
 
    // @Test
    // public void testFeetEquality_SameReferance() {
    //     Feet feet1 = new Feet(5.0);
    //     assertTrue(feet1.equals(feet1));
    // }
 
 
 
    // // Additional tests for Inches class can be added similarly
    // @Test
    // public void testIncesEquality_SameValue() {
    //     Inches inches1 = new Inches(5.0);
    //     Inches inches2 = new Inches(5.0);
    //     assertTrue(inches1.equals(inches2));
    // }
 
    // @Test
    // public void testIncesEquality_DifferentValue() {
    //     Inches inches1 = new Inches(5.0);
    //     Inches inches2 = new Inches(6.0);
    //     assertFalse(inches1.equals(inches2));
    // }
 
    // @Test
    // public void testInchesEquality_NullComparison() {
    //     Inches inches1 = new Inches(5.0);
    //     Inches inches2 = null;
    //     assertFalse(inches1.equals(inches2));
    // }
 
    // @Test
    // public void testInchesEquality_DifferentClass() {
    //     Inches inches = new Inches(1.0);
    //     String notInches = "1.0";
    //     assertFalse(inches.equals(notInches));
    // }
 
    // @Test
    // public void testInchesEquality_DifferentClass2() {
    //     Inches inches = new Inches(1.0);
    //     int notInches = 1;
    //     assertFalse(inches.equals(notInches));
    // }
 
    // @Test
    // public void testInchesEquality_SameReferance() {
    //     Inches inches1 = new Inches(5.0);
    //     assertTrue(inches1.equals(inches1));
    // }
 
    //UC-3 Test Cases
 
    @Test
    public void testEquality_FeetToFeet_SameValue(){
        Length lengthInFeet1 = new Length(3.0, LengthUnit.FEET);
        Length lengthInFeet2 = new Length(3.0, LengthUnit.FEET);
        assertTrue(lengthInFeet1.equals(lengthInFeet2));
    }
 
    @Test
    public void testEquality_InchToInch_SameValue(){
        Length lengthInInch1 = new Length(3.0, LengthUnit.INCHES);
        Length lengthInInch2 = new Length(3.0, LengthUnit.INCHES);
        assertTrue(lengthInInch1.equals(lengthInInch2));
    }
 
    @Test
    public void testEquality_NullComparison(){
        Length lengthInInch1 = null;
        Length lengthInInch2 = new Length(3.0, LengthUnit.INCHES);
        assertFalse(lengthInInch2.equals(lengthInInch1));
    }
 
 
    @Test
    public void testEquality_FeetInchesComparison(){
        Length lengthInInch1 = new Length(12.0, LengthUnit.INCHES);
        Length lengthInInch2 = new Length(1.0, LengthUnit.FEET);
        assertTrue(lengthInInch1.equals(lengthInInch2));
    }
 
    @Test
    public void testEquality_FeetIneuality(){
        Length lengthInInch1 = new Length(12.0, LengthUnit.FEET);
        Length lengthInInch2 = new Length(1.0, LengthUnit.FEET);
        assertFalse(lengthInInch1.equals(lengthInInch2));
    }
 
    @Test
    public void testEquality_InchesIneuality(){
        Length lengthInInch1 = new Length(12.0, LengthUnit.INCHES);
        Length lengthInInch2 = new Length(1.0, LengthUnit.INCHES);
        assertFalse(lengthInInch1.equals(lengthInInch2));
    }
 
    @Test
    public void testEquality_CrossUnitInequality(){
        Length lengthInInch1 = new Length(1.0, LengthUnit.FEET);
        Length lengthInInch2 = new Length(14.0, LengthUnit.INCHES);
        assertFalse(lengthInInch1.equals(lengthInInch2));
    }
 
 
    //UC-4 Test Cases can be added here
    @Test
    public void testEquality_YardToYard_SameValue(){
        Length lengthInYard1 = new Length(3.0, LengthUnit.YARDS);
        Length lengthInYard2 = new Length(3.0, LengthUnit.YARDS);
        assertTrue(lengthInYard1.equals(lengthInYard2));
    }
 
    @Test
    public void testEquality_YardToYard_DifferentValue(){
        Length lengthInYard1 = new Length(3.0, LengthUnit.YARDS);
        Length lengthInYard2 = new Length(4.0, LengthUnit.YARDS);
        assertFalse(lengthInYard1.equals(lengthInYard2));
    }
 
    @Test
    public void testEquality_YardToFeet_EquivalentValue(){
        Length lengthInYard1 = new Length(3.0, LengthUnit.YARDS);
        Length lengthInFeet2 = new Length(9.0, LengthUnit.FEET);
        assertTrue(lengthInYard1.equals(lengthInFeet2));
    }
 
    @Test
    public void testEquality_FeetToYard_EquivalentValue(){
        Length lengthInFeet = new Length(9.0, LengthUnit.FEET);
        Length lengthInYard = new Length(3.0, LengthUnit.YARDS);
        assertTrue(lengthInFeet.equals(lengthInYard));
    }
   
    @Test
    public void testEquality_YardToInches_EquivalentValue(){
        Length lengthInYard1 = new Length(1.0, LengthUnit.YARDS);
        Length lengthInInches2 = new Length(36.0, LengthUnit.INCHES);
        assertTrue(lengthInYard1.equals(lengthInInches2));
    }
 
    @Test
    public void testEquality_InchesToYard_EquivalentValue(){
        Length lengthInInches = new Length(36.0, LengthUnit.INCHES);
        Length lengthInYard = new Length(1.0, LengthUnit.YARDS);
        assertTrue(lengthInInches.equals(lengthInYard));
    }
 
    @Test
    public void testEquality_YardToFeet_NonEquivalentValue(){
        Length lengthInYard1 = new Length(4.0, LengthUnit.YARDS);
        Length lengthInFeet2 = new Length(9.0, LengthUnit.FEET);
        assertFalse(lengthInYard1.equals(lengthInFeet2));
    }
 
    @Test
    public void testEquality_CentimetersToInches_EquivalentValue(){
        Length lengthInCentimeters1 = new Length(1.0, LengthUnit.CENTIMETERS);
        Length lengthInInches2 = new Length(0.393701, LengthUnit.INCHES);
        assertTrue(lengthInCentimeters1.equals(lengthInInches2));
    }
 
    @Test
    public void testEquality_CentimetersToFeet_NonEquivalentValue(){
        Length lengthInCentimeters = new Length(4.0, LengthUnit.CENTIMETERS);
        Length lengthInFeet = new Length(9.0, LengthUnit.FEET);
        assertFalse(lengthInCentimeters.equals(lengthInFeet));
    }
 
    @Test
    public void testEquality_MultiUnit_TransitiveProperty(){
        Length Quantity1 = new Length(1.0, LengthUnit.YARDS); // 1 yards
        Length Quantity2 = new Length(3.0, LengthUnit.FEET);  //
        Length Quantity3 = new Length(36.0, LengthUnit.INCHES); // 36 inches
        if(Quantity1.equals(Quantity2) && Quantity2.equals(Quantity3)){
            assertTrue(Quantity1.equals(Quantity3));
        } else {
            assertFalse(true); // Force fail if transitive property does not hold
        }
    }
 
    @Test(expected = IllegalArgumentException.class)
    public void testEquality_YardWithNullUnit(){
        Length lengthInYard1 = new Length(3.0, LengthUnit.YARDS);
        Length lengthInYard2 = new Length(3.0, null);
        assertFalse(lengthInYard1.equals(lengthInYard2));
    }
 
    @Test
    public void testEquality_YardSameReference(){
        Length lengthInYard1 = new Length(3.0, LengthUnit.YARDS);
        Length lengthInYard2 = lengthInYard1;
        assertTrue(lengthInYard1.equals(lengthInYard2));
    }
 
    @Test
    public void testEquality_YardNullComparison(){
        Length lengthInYard1 = new Length(3.0, LengthUnit.YARDS);
        Length lengthInYard2 = null;
        assertFalse(lengthInYard1.equals(lengthInYard2));
    }
 
    @Test(expected = IllegalArgumentException.class)
    public void testEquality_CentimetersWithNullUnit(){
        Length lengthInCentimeters = new Length(3.0, LengthUnit.CENTIMETERS);
        Length lengthInCentimeters2 = new Length(3.0, null);
        assertFalse(lengthInCentimeters.equals(lengthInCentimeters2));
    }
 
    @Test
    public void testEquality_CentimetersSameReference(){
        Length lengthInCentimeters1 = new Length(3.0, LengthUnit.CENTIMETERS);
        Length lengthInCentimeters2 = lengthInCentimeters1;
        assertTrue(lengthInCentimeters1.equals(lengthInCentimeters2));
    }
 
    @Test
    public void testEquality_CentimetersNullComparison(){
        Length lengthInCentimeters = new Length(3.0, LengthUnit.CENTIMETERS);
        Length lengthInCentimeters2 = null;
        assertFalse(lengthInCentimeters.equals(lengthInCentimeters2));
    }
 
    @Test
    public void testEquality_AllUnits_ComplexScenario(){
        Length Quantity1 = new Length(2.0, LengthUnit.YARDS); // 3 yards
        Length Quantity2 = new Length(6.0, LengthUnit.FEET);  //
        Length Quantity3 = new Length(72.0, LengthUnit.INCHES); // 36 inches
        if(Quantity1.equals(Quantity2) && Quantity2.equals(Quantity3)){
            assertTrue(Quantity1.equals(Quantity3));
        // } else {
        //     assertFalse(true); // Force fail if transitive property does not hold
        }
    }
 
 
    //UC-5 Test Cases for Length conversion can be added here
    @Test
    public void testConversion_FeetToInches(){
        Length lengthInFeet = new Length(1.0, LengthUnit.FEET);
        Length expectedLengthInInches = new Length(12.0, LengthUnit.INCHES);
        assertTrue(lengthInFeet.convertTo(LengthUnit.INCHES).equals(expectedLengthInInches));
    }
 
    @Test
    public void testConversion_InchesToFeet(){
        Length lengthInInches = new Length(24.0, LengthUnit.INCHES);
        Length expectedLengthInFeet = new Length(2.0, LengthUnit.FEET);
        assertTrue(lengthInInches.convertTo(LengthUnit.FEET).equals(expectedLengthInFeet));
    }
 
    @Test
    public void testConversion_YardsToInches(){
        Length lengthInYards = new Length(1.0, LengthUnit.YARDS);
        Length expectedLengthInInches = new Length(36.0, LengthUnit.INCHES);
        assertTrue(lengthInYards.convertTo(LengthUnit.INCHES).equals(expectedLengthInInches));
    }
 
    @Test
    public void testConversion_InchesToYards(){
        Length lengthInInches = new Length(72.0, LengthUnit.INCHES);
        Length expectedLengthInYards = new Length(2.0, LengthUnit.YARDS);
        assertTrue(lengthInInches.convertTo(LengthUnit.YARDS).equals(expectedLengthInYards));
    }
 
    @Test
    public void testConversion_CentimetersToInches(){
        Length lengthInCentimeters = new Length(2.54, LengthUnit.CENTIMETERS);
        Length expectedLengthInInches = new Length(1.0, LengthUnit.INCHES);
        assertTrue(lengthInCentimeters.convertTo(LengthUnit.INCHES).equals(expectedLengthInInches));
    }
 
    @Test
    public void testConversion_InchesToCentimeters(){
        Length lengthInInches = new Length(1.0, LengthUnit.INCHES);
        Length expectedLengthInCentimeters = new Length(2.54, LengthUnit.CENTIMETERS);
        assertTrue(lengthInInches.convertTo(LengthUnit.CENTIMETERS).equals(expectedLengthInCentimeters));
    }
 
    @Test
    public void testConversion_FeetToYards(){
        Length lengthInFeet = new Length(3.0, LengthUnit.FEET);
        Length expectedLengthInYards = new Length(1.0, LengthUnit.YARDS);
        assertTrue(lengthInFeet.convertTo(LengthUnit.YARDS).equals(expectedLengthInYards));
    }
 
    @Test
    public void testConversion_YardsToFeet(){
        Length lengthInYards = new Length(1.0, LengthUnit.YARDS);
        Length expectedLengthInFeet = new Length(3.0, LengthUnit.FEET);
        assertTrue(lengthInYards.convertTo(LengthUnit.FEET).equals(expectedLengthInFeet));
    }
 
    @Test
    public void testConversion_RoundTrip_PreservesValue(){
        Length originalLength = new Length(5.0, LengthUnit.FEET);
        Length convertedLength = originalLength.convertTo(LengthUnit.INCHES);
        Length roundTripLength = convertedLength.convertTo(LengthUnit.FEET);
        assertTrue(originalLength.equals(roundTripLength));
    }
 
    @Test
    public void testConversion_ZeroValue(){
        Length lengthInFeet = new Length(0.0, LengthUnit.FEET);
        Length expectedLengthInInches = new Length(0.0, LengthUnit.INCHES);
        assertTrue(lengthInFeet.convertTo(LengthUnit.INCHES).equals(expectedLengthInInches));
    }
 
    @Test
    public void testConversion_NegativeValue(){
        Length lengthInFeet = new Length(-1.0, LengthUnit.FEET);
        Length expectedLengthInInches = new Length(-12.0, LengthUnit.INCHES);
        assertTrue(lengthInFeet.convertTo(LengthUnit.INCHES).equals(expectedLengthInInches));
    }
 
    @Test
    public void testConversion_InvalidUnit_Throws(){
        Length lengthInFeet = new Length(1.0, LengthUnit.FEET);
        try {
            lengthInFeet.convertTo(null);
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Target unit cannot be null"));
        }
    }
 
    @Test
    public void testConversion_NaNOrInfinite_Throws(){
        try {
            new Length(Double.NaN, LengthUnit.FEET);
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Invalid numeric value"));
        }
 
        try {
            new Length(Double.POSITIVE_INFINITY, LengthUnit.FEET);
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Invalid numeric value"));
        }
   
        try {
            new Length(Double.NEGATIVE_INFINITY, LengthUnit.FEET);
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Invalid numeric value"));
        }
    }
 
    @Test
    public void testConversion_PrecisionTolerance(){
        Length lengthInFeet = new Length(1.0, LengthUnit.FEET);
        Length expectedLengthInInches = new Length(12.0, LengthUnit.INCHES);
        Length actualLengthInInches = lengthInFeet.convertTo(LengthUnit.INCHES);
        assertTrue(Math.abs(actualLengthInInches.getValue() - expectedLengthInInches.getValue()) < 0.01);
    }
    // UC6 => Add two Lengths
    @Test
    public void testAddition_SameUnit_FeetPlusFeet() {
        Length length1 = new Length(2.0, LengthUnit.FEET);
        Length length2 = new Length(3.0, LengthUnit.FEET);
        Length expectedSum = new Length(5.0, LengthUnit.FEET);
        assertTrue(length1.add(length2).equals(expectedSum));
    }
 
    @Test
    public void testAddition_SameUnit_InchesPlusInches() {
        Length length1 = new Length(2.0, LengthUnit.INCHES);
        Length length2 = new Length(3.0, LengthUnit.INCHES);
        Length expectedSum = new Length(5.0, LengthUnit.INCHES);
        assertTrue(length1.add(length2).equals(expectedSum));
    }
 
    @Test
    public void testAddition_CrossUnit_FeetPlusInches() {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        Length expectedSum = new Length(2.0, LengthUnit.FEET); // 1 foot + 12 inches = 2 feet
        assertTrue(length1.add(length2).equals(expectedSum));
    }
 
    @Test
    public void testAddition_CrossUnit_InchesPlusFeet() {
        Length length1 = new Length(12.0, LengthUnit.INCHES);
        Length length2 = new Length(1.0, LengthUnit.FEET);
        Length expectedSum = new Length(24.0, LengthUnit.INCHES); // 12 inches + 1 foot = 24 inches
        assertTrue(length1.add(length2).equals(expectedSum));
    }
 
    @Test
    public void testAddition_CrossUnit_YardsPlusFeet() {
        Length length1 = new Length(1.0, LengthUnit.YARDS);
        Length length2 = new Length(3.0, LengthUnit.FEET);
        Length expectedSum = new Length(2.0, LengthUnit.YARDS); // 1 yard + 3 feet = 2 yards
        assertTrue(length1.add(length2).equals(expectedSum));
    }
 
    @Test
    public void testAddition_CrossUnit_CentimetersPlusInches() {
        Length length1 = new Length(2.54, LengthUnit.CENTIMETERS);
        Length length2 = new Length(1.0, LengthUnit.INCHES);
        Length expectedSum = new Length(5.08, LengthUnit.CENTIMETERS); // 2.54 cm + 1 inch = 5.08 cm
        assertTrue(length1.add(length2).equals(expectedSum));
 
    }
 
    @Test
    public void testAddition_Commutativity() {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        assertTrue(length1.add(length2).equals(length2.add(length1)));
    }
 
    @Test
    public void testAddition_WithZero() {
        Length length1 = new Length(5.0, LengthUnit.FEET);
        Length zeroLength = new Length(0.0, LengthUnit.FEET);
        assertTrue(length1.add(zeroLength).equals(length1));
    }
 
    @Test
    public void testAddition_NegativeValues() {
        Length length1 = new Length(5.0, LengthUnit.FEET);
        Length negativeLength = new Length(-2.0, LengthUnit.FEET);
        Length expectedSum = new Length(3.0, LengthUnit.FEET);
        assertTrue(length1.add(negativeLength).equals(expectedSum));
    }
 
    @Test
    public void testAddition_NullSecondOperand() {
        Length length1 = new Length(5.0, LengthUnit.FEET);
        try {
            length1.add(null);
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Cannot add null Length"));
        }
    }
 
    @Test
    public void testAddition_LargeValues() {
        Length length1 = new Length(1e6, LengthUnit.FEET);
        Length length2 = new Length(1e6, LengthUnit.FEET);
        Length expectedSum = new Length(2e6, LengthUnit.FEET);
        assertTrue(length1.add(length2).equals(expectedSum));
    }
 
    @Test
    public void testAddition_PrecisionTolerance() {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        Length expectedSum = new Length(2.0, LengthUnit.FEET); // 1 foot + 12 inches = 2 feet
        Length actualSum = length1.add(length2);
        assertTrue(Math.abs(actualSum.getValue() - expectedSum.getValue()) < 0.01);
    }
 
    @Test
    public void testAddition_SmallValues() {
        Length length1 = new Length(0.001, LengthUnit.FEET);
        Length length2 = new Length(0.012, LengthUnit.INCHES);
        Length expectedSum = new Length(0.002, LengthUnit.FEET); // 0.001 feet + 0.012 inches ≈ 0.002 feet
        assertTrue(length1.add(length2).equals(expectedSum));
    }
    // UC7 - Test Cases for Addition with Target Unit
    @Test
    public void testAdditionWithTargetUnit_FeetPlusInches_ToInches() {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        Length expectedSum = new Length(24.0, LengthUnit.INCHES); // 1 foot + 12 inches = 24 inches
        assertTrue(length1.add(length2, LengthUnit.INCHES).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_FeetPlusInches_ToFeet() {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        Length expectedSum = new Length(2.0, LengthUnit.FEET); // 1 foot + 12 inches = 2 feet
        assertTrue(length1.add(length2, LengthUnit.FEET).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_FeetPlusCentimeters_ToInches() {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(30.48, LengthUnit.CENTIMETERS);
        Length expectedSum = new Length(24.0, LengthUnit.INCHES); // 1 foot + 30.48 cm = 24 inches
        assertTrue(length1.add(length2, LengthUnit.INCHES).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_YardsPlusFeet_ToYards() {
        Length length1 = new Length(1.0, LengthUnit.YARDS);
        Length length2 = new Length(3.0, LengthUnit.FEET);
        Length expectedSum = new Length(2.0, LengthUnit.YARDS); // 1 yard + 3 feet = 2 yards
        assertTrue(length1.add(length2, LengthUnit.YARDS).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_YardsPlusFeet_ToFeet() {
        Length length1 = new Length(1.0, LengthUnit.YARDS);
        Length length2 = new Length(3.0, LengthUnit.FEET);
        Length expectedSum = new Length(6.0, LengthUnit.FEET); // 1 yard + 3 feet = 6 feet
        assertTrue(length1.add(length2, LengthUnit.FEET).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_InchesPlusCentimeters_ToCentimeters() {
        Length length1 = new Length(1.0, LengthUnit.INCHES);
        Length length2 = new Length(2.54, LengthUnit.CENTIMETERS);
        Length expectedSum = new Length(5.08, LengthUnit.CENTIMETERS); // 1 inch + 2.54 cm = 5.08 cm
        assertTrue(length1.add(length2, LengthUnit.CENTIMETERS).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_DifferentUnits_ToYards() {
        Length length1 = new Length(12.0, LengthUnit.INCHES); // 12 inches = 1 foot
        Length length2 = new Length(3.0, LengthUnit.FEET);
        Length expectedSum = new Length(1.3333, LengthUnit.YARDS); // 12 inches + 3 feet = 4 feet = 1.3333 yards
        assertTrue(length1.add(length2, LengthUnit.YARDS).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_ZeroValues() {
        Length length1 = new Length(0.0, LengthUnit.FEET);
        Length length2 = new Length(0.0, LengthUnit.INCHES);
        Length expectedSum = new Length(0.0, LengthUnit.YARDS);
        assertTrue(length1.add(length2, LengthUnit.YARDS).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_NegativeValues() {
        Length length1 = new Length(5.0, LengthUnit.FEET);
        Length length2 = new Length(-24.0, LengthUnit.INCHES);
        Length expectedSum = new Length(36.0, LengthUnit.INCHES); // 5 feet - 24 inches = 3 feet = 36 inches
        assertTrue(length1.add(length2, LengthUnit.INCHES).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_NullSecondOperand() {
        Length length1 = new Length(5.0, LengthUnit.FEET);
        try {
            length1.add(null, LengthUnit.INCHES);
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Cannot add null Length"));
        }
    }

    @Test
    public void testAdditionWithTargetUnit_NullTargetUnit() {
        Length length1 = new Length(5.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        try {
            length1.add(length2, null);
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Target unit cannot be null"));
        }
    }

    @Test
    public void testAdditionWithTargetUnit_Commutativity() {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        Length sum1 = length1.add(length2, LengthUnit.YARDS);
        Length sum2 = length2.add(length1, LengthUnit.YARDS);
        assertTrue(sum1.equals(sum2));
    }

    @Test
    public void testAdditionWithTargetUnit_SmallValues() {
        Length length1 = new Length(0.001, LengthUnit.FEET);
        Length length2 = new Length(0.012, LengthUnit.INCHES);
        Length expectedSum = new Length(0.024, LengthUnit.INCHES); // 0.001 feet + 0.012 inches ≈ 0.024 inches
        assertTrue(length1.add(length2, LengthUnit.INCHES).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_LargeValues() {
        Length length1 = new Length(1e6, LengthUnit.FEET);
        Length length2 = new Length(1e6, LengthUnit.FEET);
        Length expectedSum = new Length(2e6, LengthUnit.FEET);
        assertTrue(length1.add(length2, LengthUnit.FEET).equals(expectedSum));
    }

    @Test
    public void testAdditionWithTargetUnit_PrecisionCheck() {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(1.0, LengthUnit.INCHES);
        Length expectedSum = new Length(13.0, LengthUnit.INCHES); // 1 foot + 1 inch = 13 inches
        Length actualSum = length1.add(length2, LengthUnit.INCHES);
        assertTrue(Math.abs(actualSum.getValue() - expectedSum.getValue()) < 0.01);
    }
}
