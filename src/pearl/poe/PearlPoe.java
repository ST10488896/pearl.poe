/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pearl.poe;

import java.util.Scanner;

public class PearlPoe {

    
    public static boolean checkUsername(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    
    public static boolean checkPasswordComplexity(String password) {
        boolean length = password.length() >= 8;
        boolean hasUppercase = !password.equals(password.toLowerCase());
        boolean hasNumber = password.matches(".\\d.");
        boolean hasSpecialChar = password.matches(".[!@#$%^&(),.?\":{}|<>].*");

        return length && hasUppercase && hasNumber && hasSpecialChar;
    }

   
    public static boolean checkCellNumber(String cell) {
        String regex = "^\\+27\\d{9,10}$"; // South African format
        return cell.matches(regex);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String firstName, lastName, username, password, cell;

       
        System.out.print("Enter first name: ");
        firstName = sc.nextLine();

        System.out.print("Enter last name: ");
        lastName = sc.nextLine();

        System.out.print("Enter username: ");
        username = sc.nextLine();

        if (checkUsername(username)) {
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
            return;
        }

        System.out.print("Enter password: ");
        password = sc.nextLine();

        if (checkPasswordComplexity(password)) {
            System.out.println("Password successfully captured.");
        } else {
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
            return;
        }

        System.out.print("Enter South African cellphone number (with +27): ");
        cell = sc.nextLine();

        if (checkCellNumber(cell)) {
            System.out.println("Cell phone number successfully added.");
        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            return;
        }

        System.out.println("\n✅ Registration complete! You can now log in.\n");

        
        System.out.print("Enter username to login: ");
        String loginUser = sc.nextLine();

        System.out.print("Enter password to login: ");
        String loginPass = sc.nextLine();

        if (loginUser.equals(username) && loginPass.equals(password)) {
            System.out.println("Welcome " + firstName + " " + lastName + ", it is great to see you again.");
        } else {
            System.out.println("Username or password incorrect, please try again.");
        }
    }
}