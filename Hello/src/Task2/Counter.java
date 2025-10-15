package Task2;

public class Counter {
	static int count =0;
	
	public Counter() {
        count++;
    }
	 public static void displayCount() {
	        System.out.println("Number of objects created: " + count);
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Counter c1 = new Counter();
	        Counter c2 = new Counter();
	        Counter c3 = new Counter();
	        Counter c4 = new Counter();
        Counter.displayCount();
	}
}
