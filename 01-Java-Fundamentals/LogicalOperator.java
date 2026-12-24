
class LogicalOperator
{
    public static void main(String[] args)
    {
        int iNo1 = 20;
        int iNo2 = 10;

        System.out.println("Logical AND : " + ((iNo1 > 10) && (iNo2 < 20)));

        System.out.println("Logical OR : " + ((iNo1 < 10) || (iNo2 < 20)));

        System.out.println("Logical NOT : " + !(iNo1 > 10));
    }
}
