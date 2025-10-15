package Final;
import java.util.*;
public class Q2 {
	public static void main(String[] args) {
		String number="912435";
		char[]a=number.toCharArray();
		Arrays.sort(a);
		for(char c:a) {
			System.out.print(c+" ");
		}
		System.out.println();
		int sum=0;
		for (int i = 0; i < a.length; i++) {
			if (i % 2 == 0) { 
				sum += Character.getNumericValue(a[i]);
			}
		}
	System.out.println("the addition of even places are:"+sum);
	}
}
