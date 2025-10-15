
public class Car {

	int year;
	String color;
	String brand;
	int speed;
	String model;
	
	
	public void accelerate(int increment) {
		speed+=increment;
	}
	public void brake(int decrement) {
		speed-=decrement;
		if(speed<0)
			speed=0;
	}
    	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
