package protecteddemo.b;
import protecteddemo.a.Base;
public class Sub extends Base {
    public void call() {
        // Accessing protected member via inheritance across packages
        sayHello();
    }
    public static void main(String[] args) {
        new Sub().call();
    }
}
