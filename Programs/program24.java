import java.util.Scanner;
class program24
{
    public static int  Maximum(int iNo1,int iNo2,int iNo3)
    {
       if((iNo1>iNo2&&(iNo1>iNo3)))
       {
        return iNo1;
       }
       else if((iNo2>iNo1)&&(iNo2>iNo3))
       {
        return iNo2;
       }
       else
       {
        return iNo3;
       }
    }
    public static void main (String A[])
    {
        int iValue1=0,iValue2=0,iValue3=0;
        int iRet=0;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter First Number:");
        iValue1=scanner.nextInt();
        
        System.out.println("Enter Second Number:");
        iValue2=scanner.nextInt();

        System.out.println("Enter Third Number:");
        iValue3=scanner.nextInt();

        iRet=Maximum(iValue1,iValue2,iValue3);
        System.out.println("Maximum Number is: "+iRet);

    }
}