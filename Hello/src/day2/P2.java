package day2;
class Animal {
    public void speak() {
        System.out.println("Animal speaks");
    }
}

class Dog extends Animal {
    public void speak() {
        System.out.println("Dog barks");
    }
}

public class P2  {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.speak();
    }


	
}
