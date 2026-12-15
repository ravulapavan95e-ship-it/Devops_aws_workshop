
public class Addition {

    public static void main(String[] args) {

        int a;
        int b;

        if (args.length >= 2) {
            a = Integer.parseInt(args[0]);
            b = Integer.parseInt(args[1]);
        } else {
            java.util.Scanner sc = new java.util.Scanner(System.in);

            System.out.print("Enter first number: ");
            a = sc.nextInt();

            System.out.print("Enter second number: ");
            b = sc.nextInt();

            sc.close();
        }

        int sum = a + b;

        System.out.println("First number: " + a);
        System.out.println("Second number: " + b);
        System.out.println("Addition = " + sum);
    }
}
