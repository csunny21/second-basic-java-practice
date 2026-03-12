package org.example.arrays.arrays;

public class TestPattern {

// loop within a loop //
    public static void main(String[] args) {

        for(int row = 1; row <= 4; row++){ // 1 time
            //System.out.println("Row number - " + row);
            for(int col=1 ; col <= row ; col++) {
                //  System.out.print("Column Number = " + col);
                System.out.print("*" + " ");
            }
            System.out.println();
        }

        System.out.println("-----------------------------");
        for(int row = 4; row >= 1; row--){ // 1 time
            //System.out.println("Row number - " + row);
            for(int col=1 ; col <= row ; col++) {
                //  System.out.print("Column Number = " + col);
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
}



