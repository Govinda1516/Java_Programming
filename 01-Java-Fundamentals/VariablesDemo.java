
class VariablesDemo
{
    int iValue = 100;              // Instance Variable
    static int iStatic = 200;      // Static Variable

    public static void main(String[] args)
    {
        int iLocal = 300;          // Local Variable

        VariablesDemo obj = new VariablesDemo();

        System.out.println("Instance Variable : " + obj.iValue);
        System.out.println("Static Variable : " + iStatic);
        System.out.println("Local Variable : " + iLocal);
    }
}
