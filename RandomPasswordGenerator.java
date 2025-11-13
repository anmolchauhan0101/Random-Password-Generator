import java.util.Random;
import java.util.Scanner;

public class RandomPasswordGenerator 
{
public static String generatePassword(int length, int minUpperCase, int minLowerCase, int minDigits, int minSpecialChars) 
{
        String upperCaseLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerCaseLetters = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String specialCharacters = "!@#$%^&*()-_=+<>?";

        StringBuilder password = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < minUpperCase; i++) 
        {
            password.append(upperCaseLetters.charAt(random.nextInt(upperCaseLetters.length())));
        }
        for (int i = 0; i < minLowerCase; i++) 
        {
            password.append(lowerCaseLetters.charAt(random.nextInt(lowerCaseLetters.length())));
        }
        for (int i = 0; i < minDigits; i++) 
        {
            password.append(digits.charAt(random.nextInt(digits.length())));
        }
        for (int i = 0; i < minSpecialChars; i++) 
        {
            password.append(specialCharacters.charAt(random.nextInt(specialCharacters.length())));
        }
        int totalMinChars = minUpperCase + minLowerCase + minDigits + minSpecialChars;
        String allCharacters = upperCaseLetters + lowerCaseLetters + digits + specialCharacters;
        for (int i = totalMinChars; i < length; i++) 
        {
            password.append(allCharacters.charAt(random.nextInt(allCharacters.length())));
        }
        return shuffleString(password.toString(), random);
    }
    private static String shuffleString(String input, Random random) 
    {
        char[] characters = input.toCharArray();
        for (int i = 0; i < characters.length; i++) 
        {
            int randomIndex = random.nextInt(characters.length);
            char temp = characters[i];
            characters[i] = characters[randomIndex];
            characters[randomIndex] = temp;
        }
        return new String(characters);
    }
    public static int getValidIntegerInput(Scanner scanner, String prompt, int minValue) 
    {
        int number;
        while (true){
            System.out.print(prompt);
            if (scanner.hasNextInt()){
                number = scanner.nextInt();
                if (number >= minValue) {
                    break;
                } 
                else {
                    System.out.println("Please enter a number greater than or equal to " + minValue);
                }
            }
            else {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.next(); // Clear invalid input
            }
        }
        return number;
    }

    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Advanced Random Password Generator!");
        int length = getValidIntegerInput(scanner, "Enter the desired password length: ", 1);
        int minUpperCase = getValidIntegerInput(scanner, "Enter minimum number of uppercase letters: ", 0);
        int minLowerCase = getValidIntegerInput(scanner, "Enter minimum number of lowercase letters: ", 0);
        int minDigits = getValidIntegerInput(scanner, "Enter minimum number of digits: ", 0);
        int minSpecialChars = getValidIntegerInput(scanner, "Enter minimum number of special characters: ", 0);
        int totalMinChars = minUpperCase + minLowerCase + minDigits + minSpecialChars;
        if (totalMinChars > length) {
            System.out.println("Error: The sum of minimum characters exceeds the desired password length. Please try again.");
        } 
        else {
            String generatedPassword = generatePassword(length, minUpperCase, minLowerCase, minDigits, minSpecialChars);
            System.out.println("\nGenerated Password: " + generatedPassword);
            System.out.println("Password Length: " + generatedPassword.length());
        }

        scanner.close();
        System.out.println("Thank you for using the Random Password Generator!");
    }
}
