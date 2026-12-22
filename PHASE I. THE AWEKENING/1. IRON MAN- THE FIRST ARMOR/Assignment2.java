import java.util.Scanner;

public class Assignment2{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number : ");
        double A = scanner.nextDouble();

        System.out.println("Enter the second number : ");
        double B = scanner.nextDouble();

        System.out.println("Enter the thirdnumber : ");
        double C = scanner.nextDouble();

        double sum;
        double product;
        double subtraction;
        double division;
        double tripleSum;
        double tripleProduct;
        double average;

        sum = A + C;
        product = A * B;
        subtraction = A - B;
        division = A / C;
        tripleSum = A + B + C;
        tripleProduct = A * B * C;
        average = (A + B + C) / 3;

        System.out.println("The sum is :" + sum);
        System.out.println("The product is :" + product);
        System.out.println("The subtraction is :" + subtraction);
        System.out.println("The division is :" + division);
        System.out.println("The tripleProduct is :" + tripleProduct);
        System.out.println("The tripleSum is :" + tripleSum);
        System.out.println("The average is :" + average);

        scanner.close();

    }
    
}
