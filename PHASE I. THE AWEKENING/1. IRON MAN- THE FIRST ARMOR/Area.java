import java.util.Scanner;

public class Area{
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the length of the retangle: ");
        double length = scanner.nextDouble();

        System.out.println("Enter the breadth of the rectangle: ");
        double breadth = scanner.nextDouble();

        double area = length*breadth;
        System.out.println("The area of the rectangle is " + area + " cm.");
        
        


        scanner.close();
    }
    
}
