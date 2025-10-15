package Exception;
	class UnderAgeException extends Exception {
	    public UnderAgeException(String message) {
	        super(message);
	    }
	}
	class CourseNotFoundException extends Exception {
	    public CourseNotFoundException(String message) {
	        super(message);
	    }
	}
	class InsufficientPaymentException extends Exception {
	    public InsufficientPaymentException(String message) {
	        super(message);
	    }
	}
	public class OnlineCourseRegistrationSystem{
	    public static void main(String[] args) {
	    	String name = "Veeraswamy";
		    String email = "swamy.veera@nexnora.com";
		    String ageStr = "23";
		    String selectedCourse = "Java";
		    String paymentStr = "5000";
		    
		    try {
		    	if (name.isEmpty() || email.isEmpty()||email.contains(" ")||(!Character.isUpperCase(name.charAt(0)))){
		            throw new IllegalArgumentException("Name or email cannot be empty and name and email can't have space "
		            		+ "and First letter of the name should be capitals only");
		        }
		        if (!email.contains("@") || !email.contains(".com") || email.contains("@.com")) {
		            throw new IllegalArgumentException("Invalid email: must contain '@' and '.com' but '@.com' is not allowed");
		        }
		        int age;
		        try {
		            age = Integer.parseInt(ageStr);
		        }
		        catch (NumberFormatException e) {
		            System.out.println("Input Error: Age must be a valid number.");
		            return;
		        }
	 
		        
		        if (age < 18) {
		            throw new UnderAgeException("You must be at least 18 years old to register.");
		        }
	 
		        int courseFee;
		        if (selectedCourse.equalsIgnoreCase("Java")) {
		            courseFee = 5000;
		        } else if (selectedCourse.equalsIgnoreCase("Python")) {
		            courseFee = 4500;
		        } else if (selectedCourse.equalsIgnoreCase("Web Development")) {
		            courseFee = 4000;
		        } else {
		            throw new CourseNotFoundException("Selected course is not available.");
		        }
	 
		        int payment;
		        try {
		            payment = Integer.parseInt(paymentStr);
		        } catch (NumberFormatException e) {
		            System.err.println("Input Error: Payment must be a valid number.");
		            return;
		        }
	 
		        if (payment < courseFee) {
		            throw new InsufficientPaymentException("Payment is less than the course fee.");
		        }
		        else if(payment > courseFee) {
		        	throw new InsufficientPaymentException("You try to pay Extra amount than Course fee.");
		        	}
		        System.out.println(" Registration successful!");
		        System.out.println(" Student : " + name);
		        System.out.println(" Email   : " + email);
		        System.out.println(" Course  : " + selectedCourse);
		        System.out.println("Thank you for registering!");
	 
		    } catch (IllegalArgumentException | UnderAgeException | CourseNotFoundException | InsufficientPaymentException e) {
		        System.err.println("Validation Error: " + e.getMessage());
		    }
		    catch (Exception e) {
	            System.err.println("An unexpected error occurred. Please try again.");
	        }
	    }
	}

