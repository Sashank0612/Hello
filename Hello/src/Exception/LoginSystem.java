package Exception;

import java.util.*;

class LoginFailedException extends Exception {
 public LoginFailedException(String message) {
     super(message);
 }
}

public class LoginSystem {
 private static final String VALID_USERNAME = "admin";
 private static final String VALID_PASSWORD = "admin123";
 private static final int attempts = 3;

 public static void main(String[] args) {
     Scanner s = new Scanner(System.in);
     int attemptsLeft = attempts;
     System.out.println("No of attempts: "+attemptsLeft);

     while (attemptsLeft > 0) {
         try {
             System.out.print("Enter username: ");
             String username = s.nextLine().trim();
             
             System.out.print("Enter password: ");
             String password = s.nextLine().trim();

             if (username.isEmpty() || password.isEmpty()) {
                 throw new IllegalArgumentException("Error: Username or Password cannot be empty.");
             }
             if (username.length() > 6  || password.length() > 9 ) {
                 throw new IllegalArgumentException("Error: Username must be at least 5 characters and password must be at least 8 long.");
             }
             for (char ch : username.toCharArray()) {
                 if (!Character.isLetter(ch)) {
                     throw new IllegalArgumentException("Error: Username must only contain letters (a–z & A–Z).");
                 }
             }
             for (char ch : password.toCharArray()) {
                 if (!Character.isLetterOrDigit(ch)) {
                     throw new IllegalArgumentException("Error: password must only contain letters (a–z & A–Z & 0-9 Digits).");
                 }
             }
         
             if (!username.equalsIgnoreCase(VALID_USERNAME) || !password.equalsIgnoreCase(VALID_PASSWORD)) {
                 throw new LoginFailedException("Error: Incorrect username or password.");
             }
             System.out.println("\nLogin successful!");
             System.out.println("Program ended.");
             break;

         } catch (IllegalArgumentException | LoginFailedException e) {
             attemptsLeft--;
             System.out.println("\n" + e.getMessage());
             if (attemptsLeft > 0) {
                 System.out.println("Attempts left: " + attemptsLeft + "\n");
             } else {
                 System.err.println("Access denied. Maximum attempts exceeded.");
             }
         } catch (Exception e) {
             System.err.println("An unexpected error occurred. Please try again.");
             break;
         }
     }
 }
}
