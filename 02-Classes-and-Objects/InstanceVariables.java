
class Employee
{
    int empId;      //Instance Variable
    String empName; //Instance Variable
    double salary;  //Instance Variable

    void display()
    {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
    }
}

public class InstanceVariables
{
    public static void main(String[] args)
    {
        Employee e1 = new Employee();
        Employee e2 = new Employee();

        e1.empId = 101;
        e1.empName = "Govind";
        e1.salary = 25000;

        e2.empId = 102;
        e2.empName = "Rahul";
        e2.salary = 30000;

        System.out.println("Employee 1 Details:");
        e1.display();

        System.out.println("\nEmployee 2 Details:");
        e2.display();
    }
}
