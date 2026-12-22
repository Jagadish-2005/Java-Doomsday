import java.util.Scanner;

public class Assignment8 {
    public static void main(String [] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose the temperature cconversion you want from below: ");
        System.out.println("1. Celcius to Farhenheit conversion.");
        System.out.println("2. Farhenheit to celcius conversion");
        System.out.println("Select 1. for celcius to farhenheit.\n       2. for farhenheit to celcius.");
        int choice= scanner.nextInt();

        System.out.println("Enter the temperature value: ");
        double x = scanner.nextDouble();

        if(choice == 1)
        {
            double F = (x * 1.8) + 32;
            System.out.println("After conversion the value is : " + F);
        } else if(choice == 2)
        {
            double C = (x - 32) * (5/9);
            System.out.println("After conversion the value is : \" + C");
        }else
        {
            System.out.println(" Choose a correct given choice or invalid choice chosen......!!!");
        }

        scanner.close();

    }
    
}
