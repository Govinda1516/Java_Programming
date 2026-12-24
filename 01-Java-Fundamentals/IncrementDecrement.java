
class IncrementDecrement
{
    public static void main(String[] args)
    {
        int iNo = 10;

        // Pre Increment
        System.out.println("Pre Increment : " + (++iNo));

        // Post Increment
        System.out.println("Post Increment : " + (iNo++));

        System.out.println("After Post Increment : " + iNo);

        // Pre Decrement
        System.out.println("Pre Decrement : " + (--iNo));

        // Post Decrement
        System.out.println("Post Decrement : " + (iNo--));

        System.out.println("After Post Decrement : " + iNo);
    }
}
