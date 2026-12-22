public class Formatting {
    public static void main(String [] args){

        String name = "jinxs";
        int age = 21;
        char firstletter = 'J';
        boolean isStudent = true; 
        double height = 5.10;

        System.out.printf("Your name is %s.\n", name);
        System.out.printf("The first letter of your name %s is %c.\n" ,name, firstletter);
        System.out.printf("You are %d years old.\n", age);
        System.out.printf("Your height is %f.\n", height);
        System.out.printf("%s is a %b student.\n", name, isStudent);

    }
    
}
