class Parent {
    int x = 10;
    void show(){ System.out.println("Parent show"); }
}
class Child extends Parent {
    int x = 20;
    @Override void show(){
        super.show();
        System.out.println("Child show, super.x = " + super.x + ", this.x = " + this.x);
    }
}
public class SuperKeywordDemo {
    public static void main(String[] args) {
        new Child().show();
    }
}
