package exercises;

import java.util.Scanner;

public class exercise10{
    public static void main(String[] args){

       Scanner sc = new Scanner(System.in);

       int hora_inicial, hora_final, duracao;

       hora_inicial = sc.nextInt();
       hora_final = sc.nextInt();

       if (hora_inicial >= 24 || hora_inicial <= 12) {
           duracao = hora_inicial - hora_final;
       }
       else {
           duracao = 24 - hora_inicial + hora_final;

           System.out.println("O JOGO DUROU " + duracao + " HORAS");

           sc.close();
       }
    }
}