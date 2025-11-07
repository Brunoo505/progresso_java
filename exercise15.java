package exercises;

import java.util.Scanner;

public class exercise15{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int alcool = 0;
        int gasolina = 0;
        int diesel = 0;

        int valor = 0;

        while (valor != 4){
            valor = sc.nextInt();

            if (valor == 1){
                alcool += 1;
            }else if (valor == 2){
                gasolina += 1;
            }else if (valor == 3){
                diesel += 1;
            }else if (valor != 4){
                System.out.println("Valor incorreto, digite novamente.");
            }

            if (valor == 4){
                System.out.println("Muito obrigado!");
                System.out.println("Alcool: " + alcool);
                System.out.println("Gasolina: " + gasolina);
                System.out.println("Diesel: " + diesel);
            }

            sc.close();
        }
    }
}