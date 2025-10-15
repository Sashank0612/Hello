package Task2;

public class Adder {
	public int add(int a, int b) {
        return a + b;
    }
	
	public int add(int a, int b, int c) {
        return a + b + c;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Adder a = new Adder();
		
        int result1 = a.add(10, 20);  
        int result2= a.add(5, 15, 11);
        System.out.println("the first result is:"+result1);
        System.out.println("the second result is:"+result2);
	}

}
