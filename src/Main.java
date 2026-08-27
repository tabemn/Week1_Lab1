import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] results = new double[4][8];

        for (int i = 0; i < 4; i++) {

            System.out.println("Enter an integer value:");
            int x = sc.nextInt();

            results[i][0] = Math.log(x);
            results[i][1] = x * Math.log(x);
            results[i][2] = Math.pow(x, 2);
            results[i][3] = Math.pow(x, 3);
            results[i][4] = Math.pow(x, 4);
            results[i][5] = 2 * x;
            results[i][6] = 3 * x;
            results[i][7] = Math.pow(x, x);

        }
        System.out.println(Arrays.deepToString(results));
    }
}