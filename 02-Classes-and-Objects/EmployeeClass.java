
class Employee
{
    int empId;
    String empName;
    double salary;

    void display()
    {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeClass
{
    public static void main(String[] args)
    {
        Employee e1 = new Employee();

        e1.empId = 101;
        e1.empName = "Govind";
        e1.salary = 25000.50;

        e1.display();
    }
}
