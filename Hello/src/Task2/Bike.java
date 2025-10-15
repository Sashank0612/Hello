package Task2;

	class Bike extends Vehicle {
		   
	    void run() {
	        System.out.println("The bike is Smoothly running.");
	    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bike b = new Bike();
        b.run();
	}

}
	
	abstract class Vehicle {

		abstract void run();
		
	}
