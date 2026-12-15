
public class Addition {

    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println("Please provide two numbers!");
            System.exit(1);
        }

        try {

            int a = Integer.parseInt(args[0]);
            int b = Integer.parseInt(args[1]);

            int sum = a + b;

            System.out.println("--------------------------");
            System.out.println("     ADDITION PROGRAM");
            System.out.println("--------------------------");

            System.out.println("First number  : " + a);
            System.out.println("Second number : " + b);
            System.out.println("--------------------------");
            System.out.println("Addition      : " + sum);
            System.out.println("--------------------------");

        } catch (NumberFormatException e) {

            System.out.println("Please enter valid integer values!");
            System.exit(1);
        }
    }
}
