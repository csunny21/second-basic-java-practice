package org.example.Objects;

public class TestCustomerObjects {

    // code returned in main method //
    //primitive variable //
    // Customer object //
    // both belong to same package//


    public static void main(String[] args) {
      int x = 10;
       System.out.println("X = " + x);
        // both belong to same package//
        Customer custObject1 = new Customer();
        // access the object //
        custObject1.customerId = 176676L;
        custObject1.customerName = "John Matthew";
        custObject1.customerAge = 34;
        custObject1.customerStatus = true;

        System.out.println("Customer object = " + custObject1);

        Customer custObject2 = new Customer();
        System.out.println("Customer object + " + custObject2);
        // two different objects within the class, each space in the memory //
        int y = 20;
        System.out.println("Y = " + y);
        // need to initialize or compiler error//
        // object variable or reference variable //
        Customer custObject3 = null;
        System.out.println("Customer Object 3 = " + custObject3);
        // there is no object for custObject3 // exact type of initial value//
        custObject3 = new Customer();
        // objects can be initialized with a null value //
        // NullPointerException - the object is not instantiated or created yet //
        custObject3.customerId = 1000L;
        System.out.println("Customer Object 3 " + custObject3);
        // After the main will be method completed, all variables and objects will be deleted from the memory //
        // The process of deleting objects from memory by JVM is called garbage collection //
        // The manager who takes control of deleting objects from memory is called the Garbage Collector//

    }
}
