import java.util.Scanner;

class program6
{
    static public void Sum(int iNo1,int iNo2)
    {
        int iSum=0;
        iSum=iNo1+iNo2;
        System.out.println("Addition is "+iSum);
    }
    public static void main (String A[])
    {
        Scanner sobj=new Scanner(System.in);

        int iValue1=0, iValue2=0;
        
        System.out.println("Enter First Number:");
        iValue1=sobj.nextInt();

        System.out.println("Enter Second Number:");
        iValue2=sobj.nextInt();

        Sum(iValue1,iValue2);
        
    }
}