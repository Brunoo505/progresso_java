package exercises;

import java.util.Locale;
import java.util.Scanner;

public class exercise2 {

    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double pi, raio, area;

        pi = 3.14159;

        System.out.println("Type a number: ");
        raio = sc.nextDouble();

        area = pi * raio * raio;

        System.out.printf("A=%.4f%n", + area);

        sc.close();
    }
}
