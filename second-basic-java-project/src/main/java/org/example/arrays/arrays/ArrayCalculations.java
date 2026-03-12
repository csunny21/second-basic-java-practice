package org.example.arrays.arrays;

// Enhanced for loop - Java 5 - considering all the elements of an array or list or set or map //
/* index always start from 0, loop run till length of array; increment by 1
   it will fetch value of each index internally
 for ( data type variable : name of array/list/set/map){...}

 */
public class ArrayCalculations {

    public static void sumofArrayValues() {
       int[] numberArray = {10, 20,30, 40, 78};
        int sum = 0;
        // standard for loop or traditional for loop
        for (int index = 1; index < numberArray.length; index +=2) {
            sum += numberArray[index]; // shorthand operator += sum, sum = sum +10 //
        }
        System.out.println("The total: " + sum);
    }


    public static int sumOfArrayValuesWithEnhancedLoop(int[] numbersArray){
        System.out.println(numbersArray.length);
        int sum = 0;
        // Enhanced For Each Loop
        for(int valueInt : numbersArray){
            System.out.println("Value = "+ valueInt);
            if(valueInt > 20) {
                System.out.println("within If condition  = "+ valueInt);
                sum = sum + valueInt;
            }
        }
        return sum;
    }



    public static void main(String[] args) {
        sumofArrayValues(); // {10, 20, 30} = 60, belongs to main method
    }
}

