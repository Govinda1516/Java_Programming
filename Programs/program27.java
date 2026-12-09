import java.util.Scanner;
class program27
{
    public static int  Minimum(int iNo1,int iNo2,int iNo3,int iNo4)
    {
       if((iNo1<iNo2&&(iNo1<iNo3)&&(iNo1<iNo4)))
       {
        return iNo1;
       }
       else if((iNo2<iNo1)&&(iNo2<iNo3)&&(iNo2<iNo4))
       {
        return iNo2;
       }
       else if((iNo3<iNo1)&&(iNo3<iNo2)&&(iNo3<iNo4))
       {
        return iNo3;
       }
       else
       {
        return iNo4;
       }
    }
    public static void main (String A[])
    {
        int iValue1=0,iValue2=0,iValue3=0,iValue4=0;
        int iRet=0;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter First Number:");
        iValue1=scanner.nextInt();
        
        System.out.println("Enter Second Number:");
        iValue2=scanner.nextInt();

        System.out.println("Enter Third Number:");
        iValue3=scanner.nextInt();

        System.out.println("Enter Fourth Number:");
        iValue4=scanner.nextInt();

        iRet=Minimum(iValue1,iValue2,iValue3,iValue4);
        System.out.println("Minimum Number is: "+iRet);

    }
}