class Parent {
    final int value = 100;

    final void show() {
        System.out.println("Final Variable = " + value);
    }
}

class Child extends Parent {
    void display() {
        System.out.println("Child class method");
    }
}

final class Message {
    void print() {
        System.out.println("This is a final class.");
    }
}

public class FinalDemo {
    public static void main(String[] args) {
        Child obj = new Child();

        obj.show();
        obj.display();

        Message msg = new Message();
        msg.print();
    }
}
