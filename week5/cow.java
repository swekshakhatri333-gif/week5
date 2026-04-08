package week5;
interface Animal {
    void eat();
    void walk();
}

interface Printable {
    void display();
}

class cow implements Animal, Printable {
    public void eat() {
        System.out.println("Cow eats grass");
    }

    public void walk() {
        System.out.println("Cow walks on four legs");
    }

    public void display() {
        System.out.println("This is a Cow");
    }

    public static void main(String[] args) {
        cow c = new cow();
        c.eat();
        c.walk();
        c.display();
    }
} 