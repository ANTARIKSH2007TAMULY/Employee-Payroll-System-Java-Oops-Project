
import java.util.ArrayList;
import java.util.Scanner;

abstract class Employee{

    private String name;
    private int id;

    public Employee(String name,int id){
        this.name=name;
        this.id=id;
    }

    public String getName(){
        return name;

    }
    public int getid(){
        return id;
    }


    public abstract double calculatesalary();

    @Override
    public String toString(){
         return "Employee [name=" + name + ", id=" + id + ", salary=" + calculatesalary() + "]";

    }

}

class fulltimeEmployee extends Employee{
    private double monthlysalary;

    public fulltimeEmployee(String name,int id,double monthlysalary){
        super(name,id);
        this.monthlysalary=monthlysalary;
    }

    @Override
    public double calculatesalary(){
        return monthlysalary;
    }
}


class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatesalary() {
        return hoursWorked * hourlyRate;
    }
}

class payrollsystem{
    private ArrayList<Employee>Employeelist;


    public payrollsystem(){
        Employeelist=new ArrayList<>();
    }

    public void addEmployee(Employee employee){
        Employeelist.add(employee);

    }

  public void removeEmployee(int id) {
        Employee employeeToRemove = null;
        for (Employee employee : Employeelist) {
            if (employee.getid() == id) {
                employeeToRemove = employee;
                break;
            }
        }
        if (employeeToRemove != null) {
            Employeelist.remove(employeeToRemove);
        }
    }


    public void displayEmployee(){
        for(Employee employee: Employeelist){
            System.out.println(employee);
        }
    }
}


public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        payrollsystem payroll = new payrollsystem();

        System.out.print("Enter number of employees to add: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee #" + (i + 1));
            System.out.print("Enter Employee Type (1 = Full-time, 2 = Part-time): ");
            int type = sc.nextInt();

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); 
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            if (type == 1) {
                System.out.print("Enter Monthly Salary: ");
                double salary = sc.nextDouble();
                payroll.addEmployee(new fulltimeEmployee(name, id, salary));
            } else if (type == 2) {
                System.out.print("Enter Hours Worked: ");
                int hours = sc.nextInt();
                System.out.print("Enter Hourly Rate: ");
                double rate = sc.nextDouble();
                payroll.addEmployee(new PartTimeEmployee(name, id, hours, rate));
            } else {
                System.out.println("Invalid employee type. Skipping...");
            }
        }

        System.out.println("\n======= Employee Payroll Details =======");
        payroll.displayEmployee();

        sc.close();
        
    }
}
