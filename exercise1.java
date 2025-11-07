package exercises;

import java.util.Scanner;

public class exercise1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int A, B, soma;

        System.out.println("Type a number: ");
        A = sc.nextInt();

        System.out.println("Type another number: ");
        B = sc.nextInt();

        soma = A + B;

        System.out.println("SOMA = " + soma);

        sc.close();
    }
}
