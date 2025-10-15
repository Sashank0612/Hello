package Exception;
import java.util.*;
	class InvalidPinException extends Exception {
	    public InvalidPinException(String message) {
	        super(message);
	    }
	}
	class InvalidAmountException extends Exception {
	    public InvalidAmountException(String message) {
	        super(message);
	    }
	}
	class InsufficientBalanceException extends Exception {
	    public InsufficientBalanceException(String message) {
	        super(message);
	    }
	}

	public class Atm {
	    private static final String correctpin = "1234";
	     static double balance = 5000;

	    public static void main(String[] args) {
	    	try (Scanner s = new Scanner(System.in)) {
	    		 
	            System.out.print("Enter your ATM PIN: ");
	            String enteredPin = s.nextLine().trim();
	 
	            if (enteredPin.length() != 4) {
	                throw new InvalidPinException("Error: PIN must be exactly 4 digits.");
	            }
	 
	            for (char ch : enteredPin.toCharArray()) {
	                if (ch < '0' || ch > '9') {
	                    throw new InvalidPinException("Error: PIN must contain only digits.");
	                }
	            }
	 
	            if (!enteredPin.equals(correctpin)) {
	                throw new InvalidPinException("Error: Incorrect PIN entered.");
	            }
	            double amount = 5000;
	            System.out.println("Enter amount to withdraw: ₹" + amount);
	 
	            if (amount <= 0) {
	                throw new InvalidAmountException("Error: Amount must be greater than zero.");
	            }
	 
	            if (amount > balance) {
	                throw new InsufficientBalanceException("Error: Not enough balance to complete the transaction.");
	            }
	    
	            double minBalance = 500;
	            if((balance-amount)<minBalance){
	            	 throw new InsufficientBalanceException("Error: 500 minimum balance maintained.");
	            }
	            
	            balance =balance- amount;
	            System.out.println("\nWithdrawal successful.");
	            System.out.println("Remaining balance: ₹" + balance);
	            System.out.println("Thank you for using the ATM.");
	        }
	    	catch (InvalidPinException | InvalidAmountException | InsufficientBalanceException e) {
	            System.err.println(e.getMessage());
	        }
	    	catch (Exception e) {
	            System.err.println("Unexpected error. Please try again.");
	        }
	    }
	}

