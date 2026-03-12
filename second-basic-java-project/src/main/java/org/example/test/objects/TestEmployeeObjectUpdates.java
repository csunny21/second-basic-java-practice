package org.example.test.objects;

import org.example.Objects.Employee;

public class TestEmployeeObjectUpdates {

    public static void main(String[] args) {
        // we want to update the employee object//

        Employee employeeJohn = new Employee(1456L, "John", "Project1");
        Employee employeeJill = new Employee(7865L, "Jill", null); //
        System.out.println("EmployeeJohn " + employeeJohn);
        System.out.println("EmployeeJill " + employeeJill);

        // Update the EmployeeJill Project from the last project //
        // display employeeID and employee name in Upper Case //
       // System.out.println("employee ID of John = " + employeeJohn.employeeId);
       // System.out.println("employee name = " + employeeJohn.name.toUpperCase());

       // System.out.println("employee ID of Jill = " + employeeJill.employeeId);
       // System.out.println("employee name = " + employeeJill.name.toUpperCase());
        // null pointer exception because name value for jill is null from default constructor. //

        // new change in tester code //
        System.out.println("employee ID of John = " + employeeJohn.getEmployeeId());
        System.out.println("employee name = " + employeeJohn.getName().toUpperCase());

        System.out.println("employee ID of Jill = " + employeeJill.getEmployeeId());
        System.out.println("employee name = " + employeeJill.getName().toUpperCase());

        // Update the project of the employee Jill using setter methods //
      //  employeeJill.employeeId = 5423L; // Error occurred //
      //  employeeJill.project = "Project2"; // valid//
      //employeeJill.setEmployeeId(87875L);
      employeeJill.setProject("Project5");
        System.out.println("Updated information for Jill");
        System.out.println(employeeJill); // employeeJill.toString()
        System.out.println("Project assigned to employeeJill is - " + employeeJill.getProject());
    }


}
