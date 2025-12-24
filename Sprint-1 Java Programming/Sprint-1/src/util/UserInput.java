package util;

import java.util.Scanner;

public class UserInput {
	
    private static final Scanner sc = new Scanner(System.in);

    // DO NOT USE this right now
    public static Integer takeInteger() {
        return takeInteger(null);
    }

    /* Use this method for taking 'Integer' input from users
     Example: Integer id = UserInput.takeInteger("Enter user ID: "); */
    public static Integer takeInteger(String message) {
        Integer integer = null;

        try {
            if (message != null) System.out.print(message);
            integer = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception exception) {
            System.out.println("\nIncorrect Input Format. Please try again! (expect an integer)\n");
            integer = takeInteger(message);
        }

        return integer;
    }

    // DO NOT USE this right now
    public static String takeString() {
        return takeString(null);
    }

    /* Use this method for taking 'String' input from users
    Example: String name = UserInput.takeString("Enter Name: "); */
    public static String takeString(String message) {
        String string = null;

        try {
            if (message != null) System.out.print(message);
            string = sc.nextLine().trim();
        } catch (Exception exception) {
            System.out.println("\nIncorrect Input Format. Please try again! (expect a string)\n");
            string = takeString(message);
        }

        return string;
    }

    /* Use this method for taking 'Phone Number' as input from users
    Example: String phone = UserInput.takePhoneNumber("Enter Phone Number: "); */
    public static String takePhoneNumber(String message) {
        String string = null;

        try {
            System.out.print(message);
            string = sc.nextLine().trim();

            boolean isCorrect = true;
            // checking the input length (10)
            if (string.length() != 10) {
                isCorrect = false;
                System.out.println("\nIncorrect Phone Format. Please try again! (expect 10 numbers)\n");
            }
            // checking the input contains only digit
            else for (Character c: string.toCharArray()) {
                if (!Character.isDigit(c)) {
                    isCorrect = false;
                    System.out.println("\nIncorrect Phone Format. Please try again! (expect number only)\n");
                    break;
                }
            }

            if (!isCorrect) {
                string = takePhoneNumber(message);
            }
        } catch (Exception exception) {
            System.out.println("\nIncorrect Input Format. Please try again! (expect a string)\n");
            string = takeString(message);
        }

        return string;
    }
    
    public static String takeEmail(String message) {
    	String email = takeString(message);
    	
        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
        	System.out.println("\nInvalid email. Please try again!\n");
        	email = takeEmail(message);
        }
        
        return email;
    }

    /* Use this method for taking 'Password' as input from users
    Example: String password = UserInput.takePassword("Enter Password: "); */
    public static String takePassword(String message) {
        String password = takeString(message);
        
        boolean hasDigit = false, hasLowercase = false, hasUppercase = false, hasSpecialChar = false, hasOtherSpecialChars = false;
        
        if (password.length() < 8) {
        	System.out.println("Password must be at least 8 characters.");
        }
        
        for (char c: password.toCharArray()) {
        	if (Character.isDigit(c)) hasDigit = true;
        	else if (Character.isLowerCase(c)) hasLowercase = true;
        	else if (Character.isUpperCase(c)) hasUppercase = true;
        	else if (c == '@' || c == '#') hasSpecialChar = true;
        	else hasOtherSpecialChars = true; 
        } 
        
        if (!hasDigit) System.out.println("Password must contains at least 1 digit [0-9].");
        if (!hasLowercase) System.out.println("Password must contains at least 1 character [a-z].");
        if (!hasUppercase) System.out.println("Password must contains at least 1 character [A-Z].");
        if (!hasSpecialChar) System.out.println("Password must contains at least 1 special character '@' or '#'.");
        if (hasOtherSpecialChars) System.out.println("Password must not contains other special charatcers.");
        
        if (!hasDigit || !hasLowercase || !hasUppercase || !hasSpecialChar || hasOtherSpecialChars) {
        	System.out.println("\nPlease try again.\n");
        	password = takePassword(message);
        }
        	
        return password;
    }

    /* Use this method for taking 'Customer ID' (auto generated)
    Example: Integer customerID = UserInput.getConsumerID(); It will return random generated 7 digit Integer value */
    public static Integer getConsumerID() {
        Integer id = 1000000 + (int) Math.ceil(Math.random() * 9000000d);
        
        return id;
    }

	public static String takeStringWithMax(String message, int maxLength) {
		String input = takeString(message);
		
		if (input.length() > 50) {
			System.out.println("\nText too long. Please try again.\n");
			input = takeStringWithMax(message, maxLength);
		}
		
		return input;
	}
}
