class Car
{
    String brand;
    String color;
    int speed;

    void start()
    {
        System.out.println("Car is Starting...");
    }

    void display()
    {
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Speed: " + speed + " km/h");
    }
}

public class CarClass
{
    public static void main(String[] args)
    {
        Car c1 = new Car();

        c1.brand = "Tata";
        c1.color = "Black";
        c1.speed = 120;

        c1.start();
        c1.display();
    }
}
