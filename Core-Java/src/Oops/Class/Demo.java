package Oops.Class;

class pen {
    String name;
    String brand;
    String color;

    public void penInfo(){
        System.out.println("something writting...");
        System.out.print(this.name);

    }
}

class car{
    String color;
    String name;

    public void carInfo(){
        System.out.print(this.name);
        System.out.println("color is " + this.color);
    }
}

public class Demo {
    static void main() {
        pen p1 = new pen();
        p1.name="laxy pen";
        p1.color="black";
        p1.penInfo();


        car c1 = new car();
        c1.name="BMW car";
        c1.color="black";
        c1.carInfo();
    }

}
