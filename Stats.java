// Write a program in java to accept a string from the user and find out the following statistics: 
// (a)	Count of uppercase character 
// (b)	Count of lowercase character
// (c)	Count of digits
// (d)	Count of spaces

import java.util.Scanner;

public class Stats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter a string: ");
        String str = sc.nextLine();

        int uc = 0;  // uppercase count
        int lc = 0;  // lowercase count
        int dc = 0;  // digit count
        int sp = 0;  // space count

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isUpperCase(ch)) {
                uc++;
            } else if (Character.isLowerCase(ch)) {
                lc++;
            } else if (Character.isDigit(ch)) {
                dc++;
            } else if (Character.isSpaceChar(ch)) {
                sp++;
            }
        }

        System.out.println("\nUppercase: " + uc);
        System.out.println("\nLowercase: " + lc);
        System.out.println("\nDigits: " + dc);
        System.out.println("\nSpaces: " + sp+"\n");

        sc.close();
    }
}