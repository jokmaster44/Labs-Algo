package org.example.Labs;

public class Laborotorna3 {

    public static void main(String[] args) {
        double a = 0.0;
        double b = 2.0;
        int n = 10;

        double h = (b - a) / n;

        double[] xNodes = new double[n + 1];
        double[] yNodes = new double[n + 1];

        for (int i = 0; i <= n; i++) {
            xNodes[i] = a + i * h;
            yNodes[i] = function(xNodes[i]);
        }

        System.out.println("x;f(x);Lagrange(x);error");
        System.out.println("-----------------------------------------------");

        for (int i = 0; i <= 20; i++) {
            double x = a + i * ((b - a) / 20.0);

            double exactValue = function(x);
            double interpolatedValue = lagrange(x, xNodes, yNodes);
            double error = Math.abs(exactValue - interpolatedValue);

            System.out.printf("%.4f;%.10f;%.10f;%.10f%n",
                    x, exactValue, interpolatedValue, error);
        }
    }

    public static double function(double x) {
        return Math.cos(x + Math.pow(Math.cos(x), 3));
    }

    public static double lagrange(double x, double[] xNodes, double[] yNodes) {
        double result = 0.0;

        for (int i = 0; i < xNodes.length; i++) {
            double term = yNodes[i];

            for (int j = 0; j < xNodes.length; j++) {
                if (j != i) {
                    term *= (x - xNodes[j]) / (xNodes[i] - xNodes[j]);
                }
            }

            result += term;
        }
        return result;
    }
}