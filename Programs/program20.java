import java.util.Scanner;
class program20
{
    public static int  Minimum(int iNo1,int iNo2)
    {
        if(iNo1<iNo2)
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

        iRet=Minimum(iValue1,iValue2);
        System.out.println("Minimum number is: "+iRet);

    }
}