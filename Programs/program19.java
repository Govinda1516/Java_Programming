import java.util.Scanner;
class program19
{
    public static int  Maximum(int iNo1,int iNo2)
    {
        if(iNo1>iNo2)
        {
            return iNo1;
        }
        else
        {
            return iNo2;
        }
    }
    public static void main (String A[])
    {
        int iValue1=0,iValue2=0, iRet=0;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter First Number:");
        iValue1=scanner.nextInt();
        
        System.out.println("Enter Second Number:");
        iValue2=scanner.nextInt();

        iRet=Maximum(iValue1,iValue2);
        System.out.println("Maximum number is: "+iRet);

    }
}