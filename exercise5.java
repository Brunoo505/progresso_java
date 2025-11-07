package exercises;

import java.util.Scanner;
import java.util.Locale;

public class exercise5 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int codigo, quantidade;

        int codigo2, quantidade2;

        double valor1, valor2;

        double primeiro_produto, segundo_produto, valor_final;

        System.out.println("Digite o código da primeira peça: ");
        codigo = sc.nextInt();

        System.out.println("Digite a quantidade de peças: ");
        quantidade = sc.nextInt();

        System.out.println("Digite o valor da peça: ");
        valor1 = sc.nextDouble();

        primeiro_produto = quantidade * valor1;

        System.out.println("Digite o código da segunda peça: ");
        codigo2 = sc.nextInt();

        System.out.println("Digite a quantidade da segunda peça: ");
        quantidade2 = sc.nextInt();

        System.out.println("Digite o valor da segunda peça: ");
        valor2 = sc.nextDouble();

        segundo_produto = quantidade2 * valor2;

        valor_final = primeiro_produto + segundo_produto;

        System.out.printf("VALOR A PAGAR: R$%.2f%n", valor_final);

    }
}