import java.util.Scanner;
public class rectangle {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the breadth");
        float breadth =sc.nextFloat();
        System.out.println("Enter your length");
        float length = sc.nextFloat();
        float area = length*breadth;
        float perimeter = 2 *(length+breadth);
        System.out.println("Area is " + area);
        System.out.println ("Perimeter is" + perimeter);
    
    }
    
}
