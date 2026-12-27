
import java.util.Scanner;

class Calculator
{
    void addition(int a, int b)
    {
        System.out.println("Addition: " + (a + b));
    }

    void subtraction(int a, int b)
    {
        System.out.println("Subtraction: " + (a - b));
    }

    void multiplication(int a, int b)
    {
        System.out.println("Multiplication: " + (a * b));
    }
}

public class MethodInClassX
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int no1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int no2 = sc.nextInt();

        Calculator c1 = new Calculator();

        c1.addition(no1, no2);
        c1.subtraction(no1, no2);
        c1.multiplication(no1, no2);

    }
}
