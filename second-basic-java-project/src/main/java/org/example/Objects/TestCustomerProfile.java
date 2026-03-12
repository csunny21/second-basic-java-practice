package org.example.Objects; // first statement should be package instructions //
import java.util.Scanner; //second statement//
public class TestCustomerProfile {

    public static void main(String[] args) {

        Customer customerObject1 = new Customer(5634L, "John Matthew", 34, true);
        System.out.println("Newly Created Customer Object");
        System.out.println(customerObject1); // customerObject1.toString()

        // Scanner for inputs //
        // needs import statement //
        // to add import can use ctrl + spacebar //
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter if you want to update your profile Yes/ No or [Y/y] [N/n]");

        String answer = sc.next();
        System.out.println("answer = " + answer);

        // compare string values with equals method object.equals() method, not == as it will compare object address with value//
        if (answer.equals("yes") || answer.equals("y")) {
            System.out.println("answer = " + answer);
            customerObject1.updateProfile("Peter Matthew", 27);
            System.out.println("Updated Customer Object");
            System.out.println(customerObject1);
        } else {
            System.out.println("Problems");
        }
    }
}
