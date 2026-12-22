// This program demonstrates the swapping of numbers using a third variable.

import java.util.Scanner;

public class Assignment4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter your first number: ");
        int a = scanner.nextInt();

        System.out.println("Enter your secondd numer to be swapped: ");
        int b = scanner.nextInt();

        System.out.println("Before swapping: a = " + a + " and b = " +  b);

        int temp = a;
        a = b;
        b = temp  ;

        System.out.println("After swapping: a = " + a + " and b = " + b);

        scanner.close();
    }
    
}
