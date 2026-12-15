
public class Addition {

    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println("Please provide two numbers!");
            return;
        }

        try {
            int a = Integer.parseInt(args[0]);
            int b = Integer.parseInt(args[1]);

            int sum = a + b;

            System.out.println("First number: " + a);
            System.out.println("Second number: " + b);
            System.out.println("Addition = " + sum);

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid integer values!");
            System.exit(1);
        }
    }
}
