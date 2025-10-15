package Task1;
import java.util.*;
public class Q2 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the first number: ");
		double num1 = s.nextDouble();
		System.out.print("Enter the second number: ");
		double num2 = s.nextDouble();
		System.out.print("Enter an operator (+, -, *, /, %): ");
		char operator = s.next().charAt(0);
		double result;
		switch (operator) {
		case '+':
			result = num1 + num2;
			System.out.println("Result: " + result);
			break;
		case '-':
			result = num1 - num2;
			System.out.println("Result: " + result);
			break;
		case '*':
			result = num1 * num2;
			System.out.println("Result: " + result);
			break;
		case '/':
			if (num2 == 0) {
				System.out.println("Error.");
			} else {
				result = num1 / num2;
				System.out.println("Result: " + result);
			}
			break;
		case '%':
			if (num2 == 0) {
				System.out.println("Error");
			} else {
				result = num1 % num2;
				System.out.println("Result: " + result);
			}
			break;
		default:
			System.out.println("Invalid operator!");
			break;
		}
	}
}
