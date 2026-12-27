
class Student
{
    String name;
    int age;

    void display()
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class ClassAndObject
{
    public static void main(String[] args)
    {
        Student obj = new Student();

        obj.name = "Govind";
        obj.age = 22;

        obj.display();
    }
}
