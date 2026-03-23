public class Trigonometry {

    public static double arccos(double x, int n){
        if (x >1 || x <-1){
            throw new IllegalArgumentException("x must be between 1 and -1");
        }
        if (n <= 0){
            throw new IllegalArgumentException("n must be >= 0");
        }

        if (x == 1.0) return 0.0;
        if (x == -1.0) return Math.PI;

        double a = x;
        double sum = x;

        for (int i = 0; i < n; i++){
            a*= (2.0*i+1)*(2.0*i+1);
            a/= (2.0*i+2)*(2.0*i+3);
            a*=x*x;

            sum +=a;
        }

        return Math.PI/2 - sum;

    }
}
