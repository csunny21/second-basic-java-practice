package org.example.rewards;

import org.example.Objects.Customer;
//RewardPoints r1 = new RewardPoints()
//RewardPoints r1 = new RewardPoints()
// some main() method -> crate object of RewardPoints -> call applyRewardPoint()
public class RewardPoints {
   public int points; // Attribute or property or instance-level variables //
    // no parameterized constructor //
    public RewardPoints() {
        System.out.println("No parameter constructor called for RewardPoints");
        this.points = 0; // if you don't provide value for properties , compiler will provide//
    }
    public RewardPoints(int points) {
        this.points = points;
    }


    // Business Method - Assign points to customer whose age is > 50 //
    public void applyRewardPoints() {
        Customer custObject1 = new Customer(); // no parameterize constructor //
        System.out.println(custObject1); // custObject1.toString()
        // initialize the customer object //
        custObject1.customerId = 100L;
        custObject1.customerName = "ABC";
        custObject1.customerAge = 35;
        custObject1.customerStatus = true;
        System.out.println(custObject1);

    }

    public void calculatePoints () {
        int points = 100; //local variable //
        this.points = points + this.points;
        System.out.println("Updated Points = " + this.points);
    }

}
