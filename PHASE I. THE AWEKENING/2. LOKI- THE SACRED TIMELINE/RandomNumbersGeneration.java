import java.util.Random;

public class RandomNumbersGeneration {
    public static void main(String[] args){

        Random random = new Random();

        int num1;
        float num2;
        double num3;
        boolean num4;

        num1 = random.nextInt(1,25);
        num2 = random.nextFloat(1,25);
        num3 = random.nextDouble(1,25);
        num4 = random.nextBoolean();

        System.out.println(num1);
        if(num1 < 10)
        {
            System.out.println("The number is less than 10.");
        }else{
            System.out.println("The number is greater than 10 and less than 25.");
        } 

        System.out.println(num2);
        System.out.println(num3);
        System.out.println(num4);
    }
    
}
