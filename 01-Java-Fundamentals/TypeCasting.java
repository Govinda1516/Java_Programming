
class TypeCasting
{
    public static void main(String[] args)
    {
        // Implicit Type Casting
        int iNo = 100;

        double dNo = iNo;

        System.out.println("Integer : " + iNo);
        System.out.println("Double : " + dNo);

        // Explicit Type Casting
        double dValue = 99.99;

        int iValue = (int)dValue;

        System.out.println("Double : " + dValue);
        System.out.println("Integer : " + iValue);
    }
}
