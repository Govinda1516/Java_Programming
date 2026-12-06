import java.util.Scanner;

class program9
{
    
///////////////////////////////////////////////////
//
//  Function Name   :   Addition 
//  Input           :   Integer, Integer 
//  Output          :   Integer
//  Description     :   Performs addition
//  Date            :   04/10/2026
//  Author          :   Govind Sakharam Mane
//
///////////////////////////////////////////////////
/// 
    static public int Addition(
                            int iNo1,
                            int iNo2
                          )
    {
        int iSum=0;
        iSum=iNo1+iNo2;
        return iSum;
    }
///////////////////////////////////////////////////
//
//  Entry point of the application
//
///////////////////////////////////////////////////

    public static void main (String A[])
    {
        Scanner sobj=new Scanner(System.in);

        int iValue1=0, iValue2=0, iResult = 0;
        
        System.out.println("Enter First Number:");
        iValue1=sobj.nextInt();

        System.out.println("Enter Second Number:");
        iValue2=sobj.nextInt();

        iResult=Addition(iValue1,iValue2);
        System.out.println("Assition is: "+iResult);
        
    }
}


///////////////////////////////////////////////////
//     Step 5 :    Test the program
//
//      Tested test cases
//-------------------------------------------------
//      Input1      Input2      Output
//-------------------------------------------------
//      10          11          21
//      11          0           11
//      0           11          11
//      20          -9          11
//      -9          20          11
//      -20         -11         -31
//-------------------------------------------------
///////////////////////////////////////////////////