public class TypeCasting {
    public static void main(String[] args){

        int a = 10;
        double A = a;
        double b = 100.000040555;
        int B = (int) b;
        
        System.out.println(a); // wide casting- convesioon from smaller data type to bigger data type.
        System.out.println(A);
        System.out.println(b); // narrow casting- conversion a larger data type into smaller data type.
        System.out.println(B);

    }
    
}
