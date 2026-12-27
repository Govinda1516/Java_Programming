
import java.util.Scanner;

class Calculator
{
    int addition(int a, int b)
    {
        return a + b;
    }

    int subtraction(int a, int b)
    {
        return a - b;
    }

    int multiplication(int a, int b)
    {
        return a * b;
    }
}

public class InstanceMethod
{
    public static void main(String[] args)
    {
        int Addition=0, Subtraction=0, Multiplication=0;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int no1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int no2 = sc.nextInt();

        Calculator obj = new Calculator();

        Addition = obj.addition(no1, no2);
        Subtraction = obj.subtraction(no1, no2);
        Multiplication = obj.multiplication(no1, no2);

        System.out.println("Addition: " + Addition);
        System.out.println("Subtraction: " + Subtraction);
        System.out.println("Multiplication: " + Multiplication);

        
    }
}
