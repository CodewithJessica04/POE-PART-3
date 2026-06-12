/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickchatapplication;

import java.util.regex.Pattern;

/**
 * Student number: ST10508144
 * Student full name: Reneilwe Jessica Mothelesi
 * Module name: PROGRAMMING A
 * Module code: PROG5121
 * Assessment: POE PART 1, PART 2 & PART 3
 */
public class Login {
    
    private String registeredUsername;
    private String registeredPassword;
    private String registeredCellPhone;
    private String firstName;
    private String lastName;
    
    public Login() {
        this.registeredCellPhone = "";
        this.firstName = "";
        this.lastName = "";
        this.registeredPassword = "";
        this.registeredUsername = "";
    }
    
    public Login(String firstName, String lastName) {
        this.registeredCellPhone = "";
        this.firstName = firstName;
        this.lastName = lastName;
        this.registeredPassword = "";
        this.registeredUsername = "";   
    }
    
    public boolean checkUserName(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }
    
    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasUpperCase = false;
        boolean hasDigits = false;
        boolean hasSpecialChar = false;
        
        String specialCharacter = "!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?";
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            } else if (Character.isDigit(c)) {
                hasDigits = true;
            } else if (specialCharacter.contains(String.valueOf(c))) {
                hasSpecialChar = true;
            }
        }
        
        return hasUpperCase && hasDigits && hasSpecialChar;
    }
    
    public static boolean checkCellPhoneNumber(String cellPhoneNumber) {
        if (cellPhoneNumber == null || cellPhoneNumber.isEmpty()) {
            return false;
        }
        
        String regex = "^\\+27[6-8]\\d{8}$";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(cellPhoneNumber).matches();
    }
    
    public String registerUser(String username, String password, String cellPhoneNumber) {
        StringBuilder message = new StringBuilder();
        boolean isValid = true;
        
        if (!checkUserName(username)) {
            message.append("Username is not correctly formatted. ")
                   .append("Please ensure your username contains an underscore '_' ")
                   .append("and is no more than 5 characters in length.\n");
            isValid = false;
        }
        
        if (!checkPasswordComplexity(password)) {
            message.append("Password does not meet complexity requirements. ")
                   .append("Password must contain:\n")
                   .append("  - At least 8 characters\n")
                   .append("  - At least 1 capital letter\n")
                   .append("  - At least 1 number\n")
                   .append("  - At least 1 special character (!@#$%^&*()_+-=[]{};':\"\\|,.<>/?)\n");
            isValid = false;
        }
        
        if (!checkCellPhoneNumber(cellPhoneNumber)) {
            message.append("Cell phone number is not correctly formatted. ")
                   .append("Please use South African format: +27 followed by 9 digits ")
                   .append("(e.g., +27821234567)\n");
            isValid = false;
        }
        
        if (isValid) {
            this.registeredUsername = username;
            this.registeredCellPhone = cellPhoneNumber;
            this.registeredPassword = password;
            return "User registered successfully.";
        }
        
        return message.toString();
    }
    
    public boolean loginUser(String username, String password) {
        return username != null && 
               password != null && 
               username.equals(this.registeredUsername) && 
               password.equals(this.registeredPassword);
    }
    
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + " " + lastName + "! It is great to see you again.";
        } else {
            return "Username or password incorrect. Please try again.";
        }
    }
    
    // Getters and Setters
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getRegisteredUsername() {
        return registeredUsername;
    }
    
    public String getRegisteredPassword() {
        return registeredPassword;
    }
    
    public String getCellPhone() {
        return registeredCellPhone;
    }
}