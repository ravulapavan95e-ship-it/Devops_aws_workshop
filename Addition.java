import java.util.Scanner;

public class Addition{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a value: ");
        int a = sc.nextInt();

        System.out.print("Enter b value: ");
        int b = sc.nextInt();

        int c = a + b;

        System.out.println("Addition of a and b = c = " + c);

        sc.close();
    }
}