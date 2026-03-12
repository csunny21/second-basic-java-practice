package org.example.Objects;

public class TestStrings {
 /*

() -> means call to a function (java function resides in a class, hence called as methods)
new Customer();

second access level specifiers
Static
Final - You cannot make the class Parent class. You can extend from final class
Abstract

    Object class methods
     equals () and hashCode
     Constructor Methods
     -special methods: same name as class, called automatically by JVM during object creation
                 = new <class-name>() () calls the construction method
                no return type
                 public constructor method/ private constructor method
                Overloading..
    Overriding - creating new implementation for existing methods
        toString(), equals (), hashcode()
         can be done by child classes

    Overloading - can be done within the same class only
       Same method name, only number of arguments and types of arguments passed to the methods
       It can be done on method return types.

    public void add(int a, int b) {}
    public void add(int a, int b, int c) {return a + b + c}
    public int add (int a, float b) {...}

     */

    public static void main(String[] args) {

        //String Class - Local Variable//
        // String class is a final class //
        String name = "John Matthew"; // Use it like a variable //
        String string1 = new String("John Matthew"); // constructor method from String("") //
        // toString() is a method class of Object class and overridden (new implementation) given by the string class//
        System.out.println("Name = " + name.toString());
        System.out.println("String1 = " + string1.toString());
        System.out.println("-----------------------------------");
        // Customer Object //
        Customer cObj1 = new Customer(); // no parameters constructor method
        // The compiler adds a method that provides default values to the properties//
        // Default value - int: 0, String: null, float: 0.0, char: '', boolean: false //
        System.out.println(cObj1.toString()); // call cObj1.toString() implementation of to.String Method//
        System.out.println("----------------------------");

        Customer cObj2 = new Customer(); // no parameter is called //
        cObj2.customerId = 7676767L;
        cObj2.customerName = "Peter";
        cObj2.customerAge = 34;
        cObj2.customerStatus = true;
        System.out.println(cObj2.toString()); // Which object is calling the method is on the left//

        // object is created and initialized with constructor method //
        System.out.println("------------------------");
        Customer cobj3 = new Customer(4545L, "A", 23); // Constructor method is called at this statement //
        System.out.println(cobj3);

        System.out.println("--------------------------");
        Customer cObj4 = new Customer(54545L, "B", 56, true);
        System.out.println(cObj4);

    }

}
