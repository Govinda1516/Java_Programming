
class Student
{
    int rollNo;
    String name;
    String city;

    void display()
    {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("City: " + city);
    }
}

public class StudentClass
{
    public static void main(String[] args)
    {
        Student s1 = new Student();

        s1.rollNo = 101;
        s1.name = "Govind";
        s1.city = "Pune";

        s1.display();
    }
}
