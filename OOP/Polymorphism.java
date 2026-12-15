
class Calculator {

    // Method Overloading
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}

class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    // Method Overriding
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Polymorphism {

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Integer addition: " + calc.add(10, 20));
        System.out.println("Decimal addition: " + calc.add(5.5, 2.5));

        Animal animal = new Dog();
        animal.sound();
    }
}
