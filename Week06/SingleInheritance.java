class Animal {
    void speak() { System.out.println("Some sound"); }
}
class Dog extends Animal {
    void wag() { System.out.println("Dog wags tail"); }
    @Override void speak() { System.out.println("Woof!"); }
}
public class SingleInheritance {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.speak();
        d.wag();
    }
}
