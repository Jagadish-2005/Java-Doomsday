import java.util.Scanner;

public class Madlibsgame{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
          System.out.println("Enter your name: ");
          String name = scanner.nextLine();

          System.out.println("Enter an An adjective (e.g., mysterious, funny, crazy) : ");
          String adjective = scanner.nextLine();

          System.out.println("Enter the age: ");
          int age = scanner.nextInt();

          System.out.println("Enter the your height : ");
          float height = scanner.nextFloat();

          System.out.println("Enter your bank balance : ");
          double balance = scanner.nextDouble();

          System.out.println("Enter your rank : ");
          char rank = scanner.next().charAt(0);

          System.out.println("Has super power ? (true/ false) :");
          boolean hasSuperpower =scanner.nextBoolean();


         System.out.println("Meet " + name + " who is a " + adjective + " person.");
         System.out.println("He is " + age + " years Old. He is about " + height + " feet tall.His bank balance is about " + balance + " million dollors.");
         System.out.println("He is rasnked " + rank + " in the world. He has superpowers " + hasSuperpower + "." );
         System.out.println(" The mission begins......!");

          scanner.close();
    }
}
