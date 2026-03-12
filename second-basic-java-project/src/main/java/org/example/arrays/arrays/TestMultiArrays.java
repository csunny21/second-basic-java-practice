package org.example.arrays.arrays;

public class TestMultiArrays {

    public static void main(String[] args) {
        String [][] memberArray = {
                // 0, 1, 2//
                {"John", "Jill", "Peter" },
                {"35", "23", "45"},
                {"Active", "Inactive", "Active"}
        };

        System.out.println("John Details -" + memberArray[0][0]);
        System.out.println("John Details -" + memberArray[1][0]);
        System.out.println("John Details -" + memberArray[2][0]);

        System.out.println("Jill Details -" + memberArray[0][1]);
        System.out.println("Jill Details -" + memberArray[1][1]);
        System.out.println("Jill Details -" + memberArray[2][1]);

        System.out.println("Peter Details -" + memberArray[0][2]);
        System.out.println("Peter Details -" + memberArray[1][2]);
        System.out.println("Peter Details -" + memberArray[2][2]);

    }

}
