import java.util.Scanner;

public class Assignment7 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the celcius temperature value to be converted into farhenheit:  ");
        double C = scanner.nextDouble();

        double F = (C *1.8) + 32;

        System.out.println("The temperature in farhenheit is: " + F);

        scanner.close();
    }
    
}

// for convertinng from f to c use the formula-:  c = (F-32)* (5/9)
