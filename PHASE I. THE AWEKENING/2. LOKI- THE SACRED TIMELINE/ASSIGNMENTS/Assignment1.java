package ASSIGNMENTS;

import java.util.Scanner;
public class Assignment1{
    public static void main(String[] args){
      
        Scanner scanner = new Scanner(System.in);

        double principal;
        double rate;
        int timescompounded;
        int years;
        double amount;

        System.out.println("Please enter the principal amount: ");
        principal = scanner.nextDouble();

        System.out.println("Please enter the rate of intrest: ");
        rate = scanner.nextDouble() / 100;

        System.out.println("Please enter the value for times compounded: ");
        timescompounded = scanner.nextInt();

        System.out.println("Please enter the duration(time) in years: ");
        years = scanner.nextInt();

        amount = principal * Math.pow(1 + rate / timescompounded,timescompounded * years);

        System.out.printf("The total amount on proncipal amount of %.2f for %d will be %.2f .\n",principal, years, amount );

        scanner.close();
    }
}
