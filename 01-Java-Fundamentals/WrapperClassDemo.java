
class WrapperClassDemo
{
    public static void main(String[] args)
    {
        int iNo = 100;

        // Autoboxing
        Integer obj = iNo;

        // Unboxing
        int iValue = obj;

        System.out.println("Primitive Value : " + iNo);
        System.out.println("Wrapper Object : " + obj);
        System.out.println("Unboxing Value : " + iValue);
    }
}
