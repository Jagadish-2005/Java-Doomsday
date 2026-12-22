import java.util.Scanner;

public class Ifelse{
    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter your age to verify your eligibility: ");
       

     if(scanner.hasNextInt())
     {
         int age = scanner.nextInt();
     
        if(age <= 0)
        {
            System.out.println("You age is too less, or you are still not born.");
        } else if(0 < age && age < 18 )
        {
            System.out.print("You are not eeligible to vote since you are still les that 18 years old.");
        } else if(age >= 18 && age < 60)
        {
            System.out.println("You aare 18 years old so you are eligible to vote, and you are young.");
        } else if (age >= 60)
        {
            System.out.println("You are still eligible to vote and you are a senior citizen.");
        } 

    } else 
         {
            System.out.println("Please enter a corect value for age.");
         }

     scanner.close();   
     
    }
    
}
