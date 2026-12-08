import java.util.Scanner;
class program17
{
    public static void main (String A[])
    {
        int iValue1=0,iValue2=0;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter First Number:");
        iValue1=scanner.nextInt();
        
        System.out.println("Enter Second Number:");
        iValue2=scanner.nextInt();

        if(iValue1>iValue2)
        {
            System.out.println("Maximum is: "+iValue1);
        }
        else
        {
            System.out.println("Maximum is: "+iValue2);
        }
    }
}