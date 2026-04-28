// Write a Java program to replace all the ‘d’ characters with ‘f’ characters from the given string

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("\nEnter a string : ");
        String input = sc.nextLine();

        // Replace 'd' with 'f'
        String result = input.replace('d', 'f');
    
        // Display result
        System.out.println("\nUpdated string: " + result+"\n");

        sc.close();
    }
}