package practicalWork_3.task4;

//4.Напиши метод double average(int[] arr), который возвращает среднее арифметическое элементов массива.
// В main введи массив, вызови метод, выведи среднее и затем все элементы, которые больше среднего.
//Пример: 2 3 4 7 → Среднее: 4.0, больше среднего: 7

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Введите числа(для выхода 0): ");
        Scanner console = new Scanner(System.in);
        List<Integer> listNum = new ArrayList<>();
        int n = console.nextInt();
        while (true) {
            if (n == 0) {
                break;
            } else {
                listNum.add(n);
                n = console.nextInt();
            }
        }
        double averageValue = average(listNum);
        System.out.println(averageValue);

        for (int i = 0; i < listNum.size(); i++) {
            if (listNum.get(i) > averageValue) {
                System.out.println(listNum.get(i));
            }
        }
    }

    static double average(List<Integer> list) {
        if (list.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Integer num : list) {
            sum += num;
        }
        return sum / list.size();
    }
}
