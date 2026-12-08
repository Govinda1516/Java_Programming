import java.util.Scanner;
class program18
{
    public static void  Maximum(int iNo1,int iNo2)
    {
        if(iNo1>iNo2)
        {
            System.out.println("Maximum is: "+iNo1);
        }
        else
        {
            System.out.println("Maximum is: "+iNo2);
        }
    }
    public static void main (String A[])
    {
        int iValue1=0,iValue2=0;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter First Number:");
        iValue1=scanner.nextInt();
        
        System.out.println("Enter Second Number:");
        iValue2=scanner.nextInt();

        Maximum(iValue1,iValue2);

    }
}