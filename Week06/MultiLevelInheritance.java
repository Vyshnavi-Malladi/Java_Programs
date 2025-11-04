class Vehicle {
    void move() { System.out.println("Vehicle moves"); }
}
class Car extends Vehicle {
    void honk() { System.out.println("Car honks"); }
}
class SportsCar extends Car {
    void turbo() { System.out.println("Turbo boost!"); }
}
public class MultiLevelInheritance {
    public static void main(String[] args) {
        SportsCar sc = new SportsCar();
        sc.move();
        sc.honk();
        sc.turbo();
    }
}
