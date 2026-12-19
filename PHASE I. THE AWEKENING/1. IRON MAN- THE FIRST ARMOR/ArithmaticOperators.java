import java.util.Scanner;

public class ArithmaticOperators {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter your first number: ");
        float A = scanner.nextFloat();

        System.out.println("Enter your second number: ");
        float B= scanner.nextFloat();

        Float sum = A + B;
        float difference = A -B;
        float product = A *B;
        float division = A / B;
        float modulus = A % B;
        float increment = A++;
        float decrement = A--;
        float increment1 = B++;

        float result = A+ B;
        result += A;
        result -= B;
        
        // Opeartion precedence rule is applied here. The order of operations is as follows: parentheses, multiplication/division, addition/subtraction.

        double operationPrecedence;

        operationPrecedence = A + B * (A - B) / (A * B);
        System.out.println(operationPrecedence);
        System.out.println(sum);
        System.out.println(difference);
        System.out.println(product);
        System.out.println(division);
        System.out.println(modulus);
        System.out.println(increment);
        System.out.println(decrement);
        System.out.println(increment1);
        System.out.println(result);

        scanner.close();
    }

    
}
