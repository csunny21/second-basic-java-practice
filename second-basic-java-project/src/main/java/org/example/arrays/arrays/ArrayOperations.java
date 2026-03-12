package org.example.arrays.arrays;

public class ArrayOperations {

    public static void printArrayElements() {
        //create an array of int numbers //
        int[] numberArray = {10, 20, 30, 67, 54, 76};
        // Loops - Instructions will be repeated for the given amount of times //
        // begin //
        // for(initialization; condition; increment or decrement){..}//
        // index = index + 1 or index ++ is the same as (index + 1) logic error - code can go into infinite loop//
        // use index <= 0 in the condition;

        // data type to every variable //
        //int index = 0; need to remove int so doesn't double declare//
        // instructions on the array//
        for (int index = 0; index < numberArray.length; index++) {
            System.out.println("Loop = " + index);
            System.out.println("Array values -" + numberArray[index]); // values printed as well //
        }//end//
        System.out.println("Method completed!");
    }

    // parameter inserted, no need to declare//
    //int searchValue = 67//
    public static void printsearchArray() {
        int[] searchArray = {10, 20, 30, 67, 54, 76};
       int searchValue = 76;
        for (int index = 0; index < searchArray.length; index++) {
            if (searchArray[index] == searchValue) {
                System.out.println("Value found at index " + index);
                System.out.println("Search Value found - " + searchArray[index]);
                break; // come out of loop
            }
        }
        System.out.println("Method Completed");
    }


    public static boolean searchArrayElementsUpdated(int searchValue){
        // Create an array of int numbers
        int[] numberArray = {10, 20, 30, 67, 54, 76, 67};
        // int searchValue = 88;
        boolean isFlag = false;
        for( int index = 0; index < numberArray.length ;  index++ ){
            if(numberArray[index] == searchValue){
                isFlag = true;
                break; // come out of for loop and continue execution after for loop
            }
        }
        return isFlag; // either false or true
    }


    public static void main(String[] args) {
            // method calling//
            printArrayElements();
            printsearchArray();
            System.out.println("Value Found = " +  searchArrayElementsUpdated(22));
            System.out.println("Value Found = " + searchArrayElementsUpdated(5));
    }
}

