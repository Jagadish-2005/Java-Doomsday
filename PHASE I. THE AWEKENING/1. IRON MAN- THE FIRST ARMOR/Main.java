//Scanner is a object which allows us to take input from user

import java.util.Scanner;
    public class Main{
        public static void main(String[] args){
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            System.out.print("Enter your age: ");
            int age = scanner.nextInt();

            System.out.println("What is your GPA ?");
            double GPA = scanner.nextDouble();

            System.out.println("Are you a Indian ?");
            boolean isIndian = scanner.nextBoolean();

            System.out.println("Hello," + name);
            System.out.println("You are " + age +"years old");
            System.out.println("Your GPA is" +  GPA);
            System.out.println("You are Indian:" + isIndian);

            scanner.close();
        }
    }
