package exercises;

import java.util.Scanner;
import java.util.Locale;

public class exercise7 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double number;

        System.out.println("Digite um número: ");
        number = sc.nextDouble();

        if (number < 0) {
            System.out.println("NEGATIVO");
        }else {
            System.out.println("NAO NEGATIVO");
        }
        sc.close();
    }

}
