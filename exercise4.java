package exercises;

import java.util.Scanner;
import java.util.Locale;

public class exercise4 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int number1;
        float hours1, value1, result1;

        System.out.println("Type a employee's number: ");
        number1 = sc.nextInt();

        System.out.println("Type a hours: ");
        hours1 = sc.nextFloat();

        System.out.println("Type a value: ");
        value1 = sc.nextFloat();

        result1 = hours1 * value1;

        System.out.println("NUMBER = " + number1);
        System.out.printf("SALARY = U$ %.2f%n ", result1);

        sc.close();
    }
}
