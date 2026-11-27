package practicalWork_5.task3;

//3.Программа читает с клавиатуры ровно 5 целых чисел через nextInt().
// Если введено не целое число, программа выводит «Это не число, пропускаю», пропускает неверное слово и продолжает.
// Некорректные вводы в счёт пяти не идут. В конце выведи сумму и количество ошибок.

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int count=0;
        int sum=0;
        int err=0;

        while (count<5){
            try {
                int n=scanner.nextInt();
                sum+=n;
                count++;
            }catch (InputMismatchException e){
                scanner.next();
                err++;
                System.out.println("Это не число, пропускаю");
            }
        }
        System.out.println("Сумма: "+sum);
        System.out.println("Ошибок: "+err);
        scanner.close();
    }
}
