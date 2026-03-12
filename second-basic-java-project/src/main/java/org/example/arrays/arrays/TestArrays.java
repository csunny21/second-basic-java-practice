package org.example.arrays.arrays;

public class TestArrays {

    public static void main(String[] args) {
        // An array is a container object that holds a fixed number of values of a single type //
        // Create an array of integers, will have multiple of values = 10, 32, 43, 67.... use array data structure//
        // stores more than one value //
        // ex. movie hall - seat numbers, Events = Arrange in alphabetical order //
        // Why arrangement - faster retrieval, Search data, sort data //
        //Arrays are sequential data structures //
        // 600 , array size is fixed... You cannot change size of array at runtime //
        // What values to store in an array - int values/ float values/ char values //
        // Syntax - <data-type>[] array-name //
        // Example: int[]  // means it is an array int[] arr; float[] numbers = [10,23, 32, 23] //

        int[] numberArray = {10, 20, 30, 40, 50, 65, 34, 78, 32};
         //length is the property of array //
        System.out.println("The length of the array is: " + numberArray.length);
         //create an array of type strings //
        String []  stringArray = {"Cat", "Dog", "Rabbit", "Frog", "Toad", "Spider"};
        System.out.println("What is the animal? " + stringArray[0]);
        System.out.println("What is the animal? " + stringArray[1]);
        System.out.println("What is the animal? " + stringArray[2]);
        System.out.println("What is the animal? " + stringArray[3]);
        // if array index not present, then throws and array error //
        System.out.println("These are my favorite animals: " + stringArray[1] + " and " + stringArray[2]);

    }

}
