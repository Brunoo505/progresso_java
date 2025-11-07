package exercises;

import java.util.Scanner;

public class exercise3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int A, B, C, D, different;

        System.out.println("Digite o primeiro número: ");
        A = sc.nextInt();

        System.out.println("Digite o segundo número: ");
        B = sc.nextInt();

        System.out.println("Digite o terceiro número: ");
        C = sc.nextInt();

        System.out.println("Digite o quarto número: ");
        D = sc.nextInt();

        different = A * B - C * D;

        System.out.println("DIFERENÇA = " + different);
    }
}
