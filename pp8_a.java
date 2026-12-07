
class Employee {

    String name;
    int id;
    String department;

    Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    double calculatePay() {
        return 0;
    }
}

class FullTimeEmployee extends Employee {

    double fixedSalary;

    FullTimeEmployee(String name, int id, String department, double fixedSalary) {
        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }

    @Override
    double calculatePay() {
        return fixedSalary;
    }
}

class PartTimeEmployee extends Employee {

    double hourlyRate;
    int hoursWorked;

    PartTimeEmployee(String name, int id, String department,
                     double hourlyRate, int hoursWorked) {

        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends Employee {

    String projectName;
    double contractAmount;

    ContractEmployee(String name, int id, String department,
                     String projectName, double contractAmount) {

        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }

    @Override
    double calculatePay() {
        return contractAmount;
    }
}

public class pp8_a{

    public static void main(String[] args) {

        FullTimeEmployee e1 = new FullTimeEmployee(
                "Rahim", 101, "IT", 50000
        );

        PartTimeEmployee e2 = new PartTimeEmployee(
                "Karim", 102, "HR", 500, 40
        );

        ContractEmployee e3 = new ContractEmployee(
                "Hasan", 103, "Development", "Website Project", 80000
        );

        System.out.println("Full Time Employee");
        System.out.println("Name: " + e1.name);
        System.out.println("ID: " + e1.id);
        System.out.println("Department: " + e1.department);
        System.out.println("Salary: " + e1.calculatePay());

        System.out.println("----------------------");

        System.out.println("Part Time Employee");
        System.out.println("Name: " + e2.name);
        System.out.println("ID: " + e2.id);
        System.out.println("Department: " + e2.department);
        System.out.println("Salary: " + e2.calculatePay());

        System.out.println("----------------------");

        System.out.println("Contract Employee");
        System.out.println("Name: " + e3.name);
        System.out.println("ID: " + e3.id);
        System.out.println("Department: " + e3.department);
        System.out.println("Project: " + e3.projectName);
        System.out.println("Salary: " + e3.calculatePay());
    }
}
