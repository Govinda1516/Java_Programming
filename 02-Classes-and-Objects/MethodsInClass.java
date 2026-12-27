
class Calculator
{
    void addition(int a, int b)
    {
        int result = a + b;
        System.out.println("Addition: " + result);
    }

    void subtraction(int a, int b)
    {
        int result = a - b;
        System.out.println("Subtraction: " + result);
    }

    void multiplication(int a, int b)
    {
        int result = a * b;
        System.out.println("Multiplication: " + result);
    }
}

public class MethodsInClass
{
    public static void main(String[] args)
    {
        Calculator c1 = new Calculator();

        c1.addition(10, 5);
        c1.subtraction(10, 5);
        c1.multiplication(10, 5);
    }
}
