
class PrimeNumber
{
    public static void main(String[] args)
    {
        int iNo = 7;
        int iCnt = 0;

        for(int i = 1; i <= iNo; i++)
        {
            if(iNo % i == 0)
            {
                iCnt++;
            }
        }

        if(iCnt == 2)
        {
            System.out.println("Number is Prime");
        }
        else
        {
            System.out.println("Number is Not Prime");
        }
    }
}
