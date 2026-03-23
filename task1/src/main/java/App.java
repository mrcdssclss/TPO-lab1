public class App {

    public static void main (String[] args) {
        if (args.length < 2){
            System.out.println("args: <x>, [<n>]");
            return;
        }

        try {
            double x = Double.parseDouble(args[0]);
            int n = Integer.parseInt(args[1]);

            double result = Trigonometry.arccos(x, n);
            System.out.println(result);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
