
class UnaryOperator
{
    public static void main(String[] args)
    {
        int iNo = 10;

        System.out.println("Original Value : " + iNo);

        System.out.println("Unary Plus : " + (+iNo));

        System.out.println("Unary Minus : " + (-iNo));

        System.out.println("Increment : " + (++iNo));

        System.out.println("Decrement : " + (--iNo));

        System.out.println("Logical NOT : " + !(iNo > 5));
    }
}
