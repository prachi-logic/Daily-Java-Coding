import java.util.Scanner;
public class characterread{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter character");
        char ch = sc.next().charAt(2);
        System.out.println("Character is " + ch);
    }
}
