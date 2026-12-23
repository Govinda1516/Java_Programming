
class Factorial
{
    public static void main(String[] args)
    {
        int iNo = 5;
        int iFact = 1;

        for(int iCnt = 1; iCnt <= iNo; iCnt++)
        {
            iFact = iFact * iCnt;
        }

        System.out.println("Factorial is : " + iFact);
    }
}
