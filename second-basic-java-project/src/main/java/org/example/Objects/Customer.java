/**User Story
 As a developer, I want to create a Customer class with basic customer attributes so that customer details can be stored and accessed easily within the application’s memory.
 Description. The system should provide a Customer class that represents an individual customer.
 Each customer must have the following attributes:
 id (unique identifier)
 name
 age
 status (e.g., Active/Inactive)

 Objects of this class should be created and stored in memory,
 enabling the application to manage customer information during runtime.
 JRE - Java APIs + JVM(Executor Service) -> Allocate memory for objects is done by JVM

 *.java -> One Class defined in it
// class level - Access Specifier - default (not specified anything ) or public
// scope of access specifier - to whom the class definition is visible
//attributes - access specifier - [default, public, private, protected]
 default - package level visibility. Within the same package a class is visible to the other classes in the same package.
 public-
 // Access specifier - define the visibility of the class or method or attributes
 // by default your custom class ia child class of java.lang//
 // to create runtime instances or object - new keyword -
 **/
package org.example.Objects;

public class Customer extends Object{
// define attributes or class-level variables//
    public long customerId;
    public String customerName;
    public int customerAge;
    public boolean customerStatus;
     // default constructor method are added by compiler when developer does not provide it.//
    // constructor method no parameter constructor//
     public Customer() {
         System.out.println("No Parameter Constructor called for Customer");
         customerId = 0;
         customerName = null;
         customerAge = 0;
         customerStatus = false;
     }

     // properties on left to be initialized //
     // constructor method with parameters //
     public Customer(long id, String name, int age){
         this.customerId = id;
         this.customerName = name;
         // this key word refers to the current object //
         this.customerAge = age; // this.age = age; ambiguity issues on attributes name and parameter name//
         this.customerStatus = false;
     }

     public Customer(long customerId, String name, int age, boolean status) {
         this.customerId = customerId;
         this.customerName = name;
         this.customerAge = age;
         this.customerStatus = status;
     }


    // methods added by compiler - constructor methods used to construct the object at the runtime//
     // Best Practice for toString()//
     @Override
     public String toString() {
         return "Customer Object - " + customerId + " - " + customerName + " - " + customerAge + " - " + customerStatus;
     }

     // Business Methods - UpdateCustomerProfile - //
     // name cannot be null or name length cannot be greater than 15 characters //
     // System class variables - out(console), err(console), in (inputs) //
     public void updateProfile(String newName, int newAge) {
         if(newName == null || newName.length() > 16) {
             System.err.println("New Name is not as per the policy.");
         }
         else if (newAge < 14) {
             System.err.println("Age is not as per the policy.");
         } else {
             this.customerName = newName;
             this.customerAge = newAge;
         }
     }






 }





