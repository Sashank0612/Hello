package Task2;

public class Person {
String name;
Person(String name){
	this.name=name;
}
public void display() {
	System.out.println("the name is:"+name);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p=new Person("Sashank");
		p.display();
	}

}
