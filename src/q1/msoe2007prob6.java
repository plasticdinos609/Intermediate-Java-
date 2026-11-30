package q1;

import java.lang.Math;
import java.util.Scanner;

public class msoe2007prob6 {
    public static void main(String[] args) {
        var file = new Scanner(System.in);
        System.out.println("please enter a, b, and n values in the order listed. ");
        double a = file.nextDouble();
        double b = file.nextDouble();
        double n = file.nextDouble();
        double h = (b - a) / n;
        double temp = 0;
        temp += f(a);
        for (int x = 1; x < n; x++) {
            temp += 2 * f(a + x * h);
        }
        temp += f(a + n * h);
        temp *= h / 2;
        System.out.print(temp);
        file.close();
    }

    public static double f(double x) {
        return Math.exp(-x * x / 2) / Math.sqrt(2 * Math.PI);
    }
}
