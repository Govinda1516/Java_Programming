import java.util.Scanner;

class program5
{
    public static void main (String A[])
    {
        Scanner sobj=new Scanner(System.in);

        int iValue1=0, iValue2=0, iResult=0;
        
        System.out.println("Enter First Number:");
        iValue1=sobj.nextInt();

        System.out.println("Enter Second Number:");
        iValue2=sobj.nextInt();

        iResult=iValue1+iValue2;
        System.out.println("Addition is "+iResult);
    }
}