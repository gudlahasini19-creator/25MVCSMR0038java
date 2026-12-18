package week2;

class Carr{
    int speed=100;
    int series=300;
    void specific(){
        System.out.println("Car is moving");
    }
    void display(){
        System.out.println("car is " + series + " series");
        System.out.println("car is moving with speed " + speed);
    }
}
public class Car {
    public static void main(String[] args) {
        Carr obj = new Carr();
        obj.display();
        obj.specific();
    }
}
