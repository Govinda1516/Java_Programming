
class LargestNumber
{
    public static void main(String[] args)
    {
        int iNo1 = 10;
        int iNo2 = 20;
        int iNo3 = 30;

        if(iNo1 > iNo2 && iNo1 > iNo3)
        {
            System.out.println("Largest Number is : " + iNo1);
        }
        else if(iNo2 > iNo1 && iNo2 > iNo3)
        {
            System.out.println("Largest Number is : " + iNo2);
        }
        else
        {
            System.out.println("Largest Number is : " + iNo3);
        }
    }
}
