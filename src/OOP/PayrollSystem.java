package OOP;

public class PayrollSystem {
public static void main(String[] args) {

    // Create objects of subclasses
    FullTimeEmployee emp1 = new FullTimeEmployee(1001, "Hari", 55000);
    PartTimeEmployee emp2 = new PartTimeEmployee(1002, "Gita", 40, 45000);

    // Calculate salaries (Polymorphism in action)
    emp1.calculateSalary();
    emp2.calculateSalary();

    // Display employee details
    emp1.displayEmployeeDetails();
    emp2.displayEmployeeDetails();
}
}