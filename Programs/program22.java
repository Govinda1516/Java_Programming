import java.util.Scanner;
class program22
{
    public static float   Average(int iNo1,int iNo2)
    {
       float fAns=0.0f;

       //Typecasting
       fAns=((float)iNo1+(float)iNo2)/2;
       
       return fAns;
    }
    public static void main (String A[])
    {
        int iValue1=0,iValue2=0;
        float fRet=0;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter First Number:");
        iValue1=scanner.nextInt();
        
        System.out.println("Enter Second Number:");
        iValue2=scanner.nextInt();

        fRet=Average(iValue1,iValue2);
        System.out.println("Average  is: "+fRet);

    }
}