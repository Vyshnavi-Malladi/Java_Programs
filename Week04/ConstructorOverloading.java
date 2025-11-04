class Box {
    double w, h, d;
    Box() { this(1,1,1); }
    Box(double side) { this(side, side, side); }
    Box(double w, double h, double d) { this.w=w; this.h=h; this.d=d; }
    double volume() { return w*h*d; }
}
public class ConstructorOverloading {
    public static void main(String[] args) {
        Box a = new Box();
        Box b = new Box(3);
        Box c = new Box(2,4,6);
        System.out.println(a.volume());
        System.out.println(b.volume());
        System.out.println(c.volume());
    }
}
