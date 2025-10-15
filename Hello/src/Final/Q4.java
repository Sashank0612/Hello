package Final;
public class Q4 {
	public static void main(String[] args) {
		int[] a = {1, 5, 4, 6, 3, 7, 8};
		int n = a.length + 1; 
		int expectedSum = n * (n + 1) / 2;
		int sum = 0;
		for (int num : a) {
			sum += num;
		}
		int missing = expectedSum - sum;
		System.out.println("Missing number is " + missing);
	}
}


