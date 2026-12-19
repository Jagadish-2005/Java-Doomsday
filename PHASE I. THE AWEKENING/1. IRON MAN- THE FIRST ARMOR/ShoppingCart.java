import java.util.Scanner;

public class ShoppingCart {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Hello, would you please tell me what you want to buy ? : ");
        String name = scanner.nextLine();

        System.out.println("the price is : ");
        float price = scanner.nextFloat();


        System.out.println("The price of " + name + " is " + price + " dollars. ");

        System.out.println("Tekk me how many " + name + " you want to buy ? : ");
        float quantity = scanner.nextFloat();

        float TotalPrice =0;
        TotalPrice = price * quantity ;

        System.out.println("The price for " + quantity + " " + name + " is " + TotalPrice + ".");
        System.out.println("Have a nice day.....!");
        System.out.println("Vist us agin......!");

        scanner.close();


    }
    
}
