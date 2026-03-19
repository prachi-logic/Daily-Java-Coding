import java.util.Scanner;
public class sum2 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("tell your first number");
        int num1=sc.nextInt();
        System.out.println("tell your second number");
        int num2=sc.nextInt();
        int sum = num1+num2;
        int subtraction = num1-num2;
        int multiplication =num1*num2;
        int division = num1/num2;
        System.out.println("sum is " + sum);
        System.out.println("subtraction is" + subtraction);
        System.out.println("multiplication is" + multiplication);
        System.out.println("division is "+ division);
    }
    
}
