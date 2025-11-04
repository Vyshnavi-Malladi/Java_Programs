class AnimalRP {
    void sound(){ System.out.println("Generic"); }
}
class Cat extends AnimalRP {
    void sound(){ System.out.println("Meow"); }
}
class Cow extends AnimalRP {
    void sound(){ System.out.println("Moo"); }
}
public class RuntimePolymorphism {
    public static void main(String[] args) {
        AnimalRP a;
        a = new Cat(); a.sound();
        a = new Cow(); a.sound();
    }
}
