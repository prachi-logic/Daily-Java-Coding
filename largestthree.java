import java.util.Scanner;
public class largestthree {
    public static void main(String[] args) {
        float a,b,c;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your first number");
         a = sc.nextFloat();
        System.out.println("Enter your second number");
         b = sc.nextFloat();
        System.out.println("Enter your third number");
         c = sc.nextFloat();
        if(a>b && a>c){
            System.out.println("Largest num is:" + a);
        }else if (b>a&&b>c){
            System.out.println("largest num is b:" + b);
        }else{
            System.out.println("largest number is :"+ c);
        }
    
        
    }
    
}
