package exercises;

import java.util.Scanner;

public class exercise9 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int A, B;

        A = sc.nextInt();
        B = sc.nextInt();

        if (A % B == 0 || B % A == 0) {
            System.out.println("Múltiplo.");
        }
        else {
            System.out.println("Não é múltiplo.");
        }
    }
}