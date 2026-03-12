package org.example.Objects;

public class TestCustomerObjectsEquality {

    public static void main(String[] args) {
        //Instantation of Customer Object //
        Customer custObject1 = new Customer();
        // Initialization of attributes //
        custObject1.customerId = 1243L;
        custObject1.customerName = "John";
        custObject1.customerAge = 34;
        custObject1.customerStatus = true;

        // Displaying the values of Object Attributes //
        System.out.println("Address of custObject1 = " + custObject1 );
        System.out.println("Customer ID: " + custObject1.customerId);
        System.out.println("Customer Name is: " + custObject1.customerName);
        System.out.println("Customer Age is: " + custObject1.customerAge);
        System.out.println("Customer Status: " + custObject1.customerStatus);

        System.out.println("--------------------------------------");        // Create another object //
        Customer custObject2 = new Customer();
        // Initialization of attributes //
        custObject2.customerId = 12435L;
        custObject2.customerName = "John";
        custObject2.customerAge = 34;
        custObject2.customerStatus = true;
        // Displaying the values of Object Attributes //
        System.out.println("Address of custObject2 = " + custObject2 );
        System.out.println("Customer ID: " + custObject2.customerId);
        System.out.println("Customer Name is: " + custObject2.customerName);
        System.out.println("Customer Age is: " + custObject2.customerAge);
        System.out.println("Customer Status: " + custObject2.customerStatus);
        // two object, same properties //

        System.out.println("---------------------------------------");
        // Comparing two primitive values == values are compared //
        int x = 10;
        int y = 10;

        if (x == y) {
            System.out.println("x and y are equal");
        } else {
            System.out.println("x and y are not equal");
        }
        System.out.println("---------------------------------------");

        // To compare 2 objects == ,addresses are compared not values for the properties //
        if (custObject1 == custObject2) {
            System.out.println("Both Objects are equal");
        } else {
            System.out.println("Objects are not equal"); // addresses are different//
        }

        // To compare 2 objects with their attribute values //
        if(custObject1.customerId == custObject2.customerId) {
            System.out.println("Both objects have the same value for customer ID");
        } else {
            System.out.println("Both objects have different values for customer ID");
        }


    }   // main() closing //
}       // closing of classes //
