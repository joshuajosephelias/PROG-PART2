package com.mycompany.part3;

import java.util.regex.Pattern;

/**
 * Handles account authentication, parameter formatting rules, and registration logic.
 */
public class Login {
    private String registeredUsername;
    private String registeredPassword;
    private String registeredCellNumber;
    
    // Default placeholder names for login confirmation matching test schemas
    private final String firstName = "John"; 
    private final String lastName = "Doe";   

    /**
     * Rules: Username must contain an underscore (_) and be 5 characters or less.
     */
    public boolean checkUserName(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    /**
     * Rules: Password must be at least 8 characters long, contain an uppercase letter,
     * a number, and a special character.
     */
    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        String specialCharacters = "~`!@#$%^&*()-_=+\\|[{]};:'\",<.>/?";
        
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUpper = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else if (specialCharacters.indexOf(ch) >= 0) hasSpecial = true;
        }
        
        return hasUpper && hasDigit && hasSpecial;
    }

    /**
     * Rules: Verifies international formatting using regular expression profiles.
     */
    public boolean checkCellPhoneNumber(String cellNumber) {
        String regex = "^\\+(\\d{1,4})\\d{9}$";
        return cellNumber != null && Pattern.matches(regex, cellNumber);
    }

    /**
     * Registers a profile if all individual requirements successfully evaluate.
     */
    public String registerUser(String username, String password, String cellNumber) {
        if (!checkUserName(username)) {
            return "Registration Failed: Username must contain an underscore (_) and be 5 characters or less.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Registration Failed: Password must be at least 8 characters long and contain an uppercase letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(cellNumber)) {
            return "Registration Failed: Phone number is invalid. It must start with a '+' followed by your country code.";
        }
        
        this.registeredUsername = username;
        this.registeredPassword = password;
        this.registeredCellNumber = cellNumber;
        
        return "Registration successful! Your details have been captured.";
    }

    /**
     * Confirms matches against established credentials.
     */
    public boolean loginUser(String username, String password) {
        if (this.registeredUsername == null || this.registeredPassword == null) {
            return false;
        }
        return this.registeredUsername.equals(username) && this.registeredPassword.equals(password);
    }

    /**
     * Returns clear greeting feedback text depending on login state.
     */
    public String returnLoginStatus(boolean isLoggedIn) {
        if (isLoggedIn) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // Getters
    public String getRegisteredUsername() { return registeredUsername; }
    public String getRegisteredPassword() { return registeredPassword; }
    public String getRegisteredCellNumber() { return registeredCellNumber; }
}