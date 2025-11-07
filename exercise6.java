package exercises;

import java.util.Scanner;
import java.util.Locale;

public class exercise6 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        float A, B, C;

        A = sc.nextFloat();
        B = sc.nextFloat();
        C = sc.nextFloat();

        float triangle, circle, trapeze, square, rectangle;

        triangle = (A * C) / 2;

        System.out.printf("TRIANGLE: %.3f%n", triangle);

        float pi;

        pi =  3.14159F;

        circle = pi * C * C;

        System.out.printf("CIRCLE: %.3f%n", circle);

        trapeze = (A + B) * C / 2;

        System.out.printf("TRAPEZE: %.3f%n", trapeze);

        square = (B * B);

        System.out.printf("SQUARE: %.3f%n", square);

        rectangle = (A * B);

        System.out.printf("RECTANGLE: %.3f%n", rectangle);

    }
}
