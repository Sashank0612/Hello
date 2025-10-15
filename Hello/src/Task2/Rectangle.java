package Task2;

public class Rectangle {
int length;
int width;
Rectangle(){
	length=1;
	width=1;
}
public Rectangle(int length, int width){
	this.length=length;
	this.width=width;
}

public int methodArea() {
	return length * width;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Rectangle r=new Rectangle();
Rectangle r1=new Rectangle(12,44);
System.out.println("the area of rectangle:"+r.methodArea());
System.out.println("the area of rectangle:"+r1.methodArea());
	}

}
