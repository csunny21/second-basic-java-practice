/*

Benefits of Encapsulation:

Encapsulation offers several significant advantages in software development:
Data Hiding/Security: Sensitive data is protected from unauthorized direct access or misuse.

Better Control: It allows for control over how data is accessed and modified, enabling fields to be
read-only (only providing a getter) or write-only (only providing a setter).

Flexibility and Maintainability: Internal implementation details can be changed within a class without affecting the
external code that uses the class's public methods (provided the method signature remains the same).

Java APIs - LocalDate

[] - Arrays are objects in java
int[] arr = {10 ,20, 30};
int [] arr = new int[size]; array has fixed length, data is sequential

Working with collections Java API
  - Based on data structures -
  - add, update, delete from the data structure
Read the data from some source ---> Java Object

- Java.util package -
Collection - is a group of objects - you can not add primitive values
    (basic data type: int, double, float, long)
Array - sequential, index number start with 0, duplicate values
Array has fixed problem
java.util.arrayList class - Dynamic, add , update , delete data
List []
Set {} - no duplicate, no order for date
Map <key, value >
    Category <1, "Category1">

 */

package org.example.Objects;

import java.time.LocalDate;
import java.time.Month;

public class TestOrderInfo {


    public static void main(String[] args) {
        // LocalDate OrderDate = tempDate //
        // String Products = products //
        LocalDate tempDate = LocalDate.of(2026, Month.JANUARY, 23);
        String [] products = {"A", "B", "C"};
        Order order1 = new Order(54452L, tempDate,products,"John",67.45);
        System.out.println("Order ID = " + order1.getOrderId());
        System.out.println("Order Date " + order1.getOrderDate());
        for( String value: order1.getProduct()) {
            System.out.println("Product = " + value + " ");
        }
        System.out.println("Customer name " + order1.getCustomerName());

        // creating array with new keyword //
        String[] tempProducts = new String[4];
        tempProducts[0] = "A";
        tempProducts[1] = "B";
        tempProducts[2] = "C";
        tempProducts[3] = "D";
        Order order2 = new Order(3453L,
                LocalDate.of(2026,Month.JANUARY,25),
                new String[] {"A", "B", "C"},
                "Jill",
                56.56);
    }
}
