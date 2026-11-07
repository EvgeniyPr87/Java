package practicalWork_3.task1;

//1.Пользователь вводит n, затем n целых чисел. Найди максимальный элемент и индекс его первого вхождения.
//Пример: 5 и числа 3 9 2 9 1 → Максимум: 9, индекс: 1

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Введите число n: ");
        Scanner console = new Scanner(System.in);
        int n = console.nextInt();

        if (n <= 0) {
            System.out.println("Число должно быть больше нуля");
            return;
        }

        int[] arrNumbers = new int[n];

        System.out.println("Введите " + n + " чисел:");
        for (int i = 0; i < n; i++) {
            arrNumbers[i] = console.nextInt();
        }
        int max = arrNumbers[0];
        int index = 0;

        for (int i = 1; i < n; i++) {
            if (arrNumbers[i] > max) {
                max = arrNumbers[i];
                index = i;
            }
        }
        System.out.println("MAX: " + max);
        System.out.println("index: " + index);

    }
}
