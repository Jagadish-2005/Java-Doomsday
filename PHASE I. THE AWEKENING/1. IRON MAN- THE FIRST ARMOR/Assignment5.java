import java.util.Scanner;

public class Assignment5 {
    public static  void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        double num1 = scanner.nextDouble();

        System.out.println("Enter the second number: ");
        double num2 = scanner.nextDouble();

        System.out.println("Before swapping: first number is : " + num1 + " and second number is : " + num2);
        
        // let a= 10 and b = 20
        num1 = num1 + num2;   // a= a + b = 10 +20 =30
        num2 = num1- num2;   // b = a - b = 30-20 = 10
        num1 = num1 - num2;  // a = a-b = 30-10 = 20

        System.out.println("After swapping: first number is : " + num1 + " and second number is : " + num2);

        scanner.close();

    }
    
}
