
import java.util.Scanner;

class Student
{
    int rollNo;
    String name;

    void display()
    {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }
}

public class ObjectCreation
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int roll=0;
        String str="";

        System.out.print("Enter Roll Number: ");
        roll = sc.nextInt();

        sc.nextLine(); // Consume the newline character left by nextInt()

        System.out.print("Enter Name: ");
        str = sc.nextLine();

        Student s1 = new Student();

        s1.rollNo = roll;
        s1.name = str;

        s1.display();

    }
}
