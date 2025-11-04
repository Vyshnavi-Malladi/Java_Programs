abstract class Shape {
    abstract double area();
}
class Circle extends Shape {
    double r;
    Circle(double r){this.r=r;}
    double area(){return Math.PI*r*r;}
}
class Rectangle extends Shape {
    double w,h;
    Rectangle(double w,double h){this.w=w;this.h=h;}
    double area(){return w*h;}
}
class Triangle extends Shape {
    double b,h;
    Triangle(double b,double h){this.b=b;this.h=h;}
    double area(){return 0.5*b*h;}
}
public class AbstractAreas {
    public static void main(String[] args) {
        Shape[] s = {new Circle(3), new Rectangle(4,5), new Triangle(6,7)};
        for (Shape sh : s) System.out.println(sh.getClass().getSimpleName() + " area = " + sh.area());
    }
}
