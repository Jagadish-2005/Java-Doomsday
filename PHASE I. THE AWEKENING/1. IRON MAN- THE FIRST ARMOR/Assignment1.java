import java.util.Scanner;
public class Assignment1 {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);

        double A;
        double B;

        System.out.println("Enter the value of A: ");
        A = scanner.nextDouble();

        System.out.println("Enter the value of B : ");
        B = scanner.nextDouble();
        
        double sum = A +B;
        System.out.println("The sum of AA and B is " + sum );

        scanner.close();
    }
    
}
