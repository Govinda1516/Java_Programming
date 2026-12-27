
class Student
{
    int rollNo;
    String name;

    void display()
    {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("----------------");
    }
}

public class MultipleObject
{
    public static void main(String[] args)
    {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.rollNo = 101;
        s1.name = "Govind";

        s2.rollNo = 102;
        s2.name = "Rahul";

        s3.rollNo = 103;
        s3.name = "Ganesh";

        s1.display();
        s2.display();
        s3.display();
    }
}
