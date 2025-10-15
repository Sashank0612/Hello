package Task1;
import java.util.*;
public class Q4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a 4-digit number: ");
		int number = sc.nextInt();
		if (number < 1000 || number > 9999) {
			System.out.println("Invalid input!.");
		} 
		else {
			int firstDigit = number / 1000;// 5665 o/p-5
			int secondDigit = (number / 100) % 10;//o/p-56%10-6
			int thirdDigit = (number / 10) % 10;// 566%10-6
			int lastDigit = number % 10;//5
			int sum = firstDigit + lastDigit;
			int difference = thirdDigit - secondDigit;
			int result = sum * difference;
			System.out.println("Output: " + result);
		}
	}

}
