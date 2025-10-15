package Task2;
class Animal {
    public void sound() {
        System.out.println("make a sound!");
    }
}
class Cat extends Animal {
	public void sound() {
        System.out.println("meow meow!");
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal a = new Animal();
        Cat c = new Cat();
        a.sound();
        c.sound();
	}
}

