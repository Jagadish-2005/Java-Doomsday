import java.util.Scanner;

public class Assignment6 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        double num1 = scanner.nextDouble();

        System.out.println("Enter the second number: ");
        double num2 = scanner.nextDouble();

        System.out.println("Enter the third number: ");
        double num3 = scanner.nextDouble();

        System.out.println("the original sequence is :  " + num1 + " " + num2 + " " + num3);

        double temp = num1;
        num1 = num2;
        num2 = num3;
        num3 = temp;

        System.out.println("the rotation sequence is :  " + num1 + " " + num2 + " " + num3);

        scanner.close();

    }
    
}
