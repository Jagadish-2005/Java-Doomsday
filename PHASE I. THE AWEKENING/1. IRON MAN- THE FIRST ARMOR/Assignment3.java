import java.util.Scanner;

public class Assignment3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        double num1 = scanner.nextDouble();

        System.out.println("Enter the second number: ");
        double num2 = scanner.nextDouble();

        System.out.println("Select any of the following operator: + , - , *, / ");
        char operator = scanner.next().charAt(0);

        if (operator ==  '+')
        {
            double sum = num1 + num2;
            System.out.println("The sum of " + num1 + " and" + num2 + " is : " + sum);

        } else if (operator =='-')
        {
            double difference = num1 - num2;
            System.out.println("The difference of " + num1 + " and" + num2 + " is : " + difference);
         } else if (operator == '*')
         {
            double product = num1 * num2;
            System.out.println("The product of " + num1 + " and" + num2 + " is : " + product);

        } else if(operator == '/')
        {
            if(num2 !=0)
            {
                double division = num1/ num2;
                System.out.println("The division of " + num1 + " and" + num2 + " is : " + division);
                         } else{
            System.out.println("Please choose the value of seconf number other than 0.");
        } 
        } else {
            System.out.println("Choose a valid operator from the above provide list.");
        }

        scanner.close();
        
    }
    
}
