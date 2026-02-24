package com.in28minutes.oops;

public class EmployeeTest {
    public static void main(String[] args) {
        HourlyEmployee[] hourlyEmployees = new HourlyEmployee[5];
        SalariedEmployee[] salariedEmployees = new SalariedEmployee[5];
        VolunteerEmployee[] volunteerEmployees = new VolunteerEmployee[5];

        hourlyEmployees[0] = new HourlyEmployee(991, "John", "Doe", 20, 80); 
        hourlyEmployees[1] = new HourlyEmployee(992, "Jane", "Smith", 18, 85);
        hourlyEmployees[2] = new HourlyEmployee(993, "Jake", "Taylor", 25, 75);
        hourlyEmployees[3] = new HourlyEmployee(994, "Sam", "Brown", 22, 90);
        hourlyEmployees[4] = new HourlyEmployee(995, "Lisa", "White", 30, 60);

        salariedEmployees[0] = new SalariedEmployee(996, "Alex", "Johnson", 1500);
        salariedEmployees[1] = new SalariedEmployee(997, "Chris", "Lee", 2000);
        salariedEmployees[2] = new SalariedEmployee(998, "Sara", "Wong", 1800);
        salariedEmployees[3] = new SalariedEmployee(999, "Paul", "Green", 2200);
        salariedEmployees[4] = new SalariedEmployee(1000, "Emily", "Clark", 2500);

        volunteerEmployees[0] = new VolunteerEmployee(1001, "Tom", "Harris");
        volunteerEmployees[1] = new VolunteerEmployee(1002, "Nina", "Baker");
        volunteerEmployees[2] = new VolunteerEmployee(1003, "Laura", "King");
        volunteerEmployees[3] = new VolunteerEmployee(1004, "Mark", "Hill");
        volunteerEmployees[4] = new VolunteerEmployee(1005, "Sophia", "Young");

        System.out.println("Hourly Employees:");
        for (HourlyEmployee emp : hourlyEmployees) {
            displayEmployeeInfo(emp);
        }

        System.out.println("\nSalaried Employees:");
        for (SalariedEmployee emp : salariedEmployees) {
            displayEmployeeInfo(emp);
        }

        System.out.println("\nVolunteer Employees:");
        for (VolunteerEmployee emp : volunteerEmployees) {
            displayEmployeeInfo(emp);
        }
    }

    public static void displayEmployeeInfo(Employee emp) {
        System.out.println("Employee ID: " + emp.getEmployeeID());
        System.out.println("Employee First Name: " + emp.getFirstName());
        System.out.println("Employee Last Name: " + emp.getLastName());
        System.out.println(emp.getSalaryInfo());
        System.out.println();
    }
}

