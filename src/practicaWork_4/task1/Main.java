package practicaWork_4.task1;

//1.Необходимо написать программу, которая:
//Создаёт массив из 7 элементов типа double.
//Запрашивает у пользователя температуру за каждый день недели.
//Вычисляет среднюю температуру за неделю.
//Находит самую высокую и самую низкую температуру.
//Подсчитывает количество дней, когда температура была выше средней.
//Выводит все результаты на экран.
//Дополнительное условие: вычисление средней температуры должно выполняться в отдельном методе.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Введите температуру(пн. вт. ср. чт. пт. сб. вс.):");
        Scanner consolT = new Scanner(System.in);

        double[] temperaturs = new double[7];

        for (int i = 0; i < temperaturs.length; i++) {
            double tempDay = consolT.nextDouble();
            temperaturs[i] = tempDay;
        }

        double averageT = averageTemperature(temperaturs);

        double max = temperaturs[0];

        for (int i = 1; i < temperaturs.length; i++) {
            if (temperaturs[i] > max) {
                max = temperaturs[i];
            }
        }

        double min = temperaturs[0];

        for (int i = 1; i < temperaturs.length; i++) {
            if (temperaturs[i] < min) {
                min = temperaturs[i];
            }
        }

        int countDay = 0;

        for (int i = 0; i < temperaturs.length; i++) {
            if (temperaturs[i] > averageT) {
                countDay++;
            }

        }

        System.out.println("Средняя температура за неделю: " + averageT);
        System.out.println("MIN температура за неделю: " + min);
        System.out.println("MAX температура за неделю: " + max);
        System.out.println("Количество дней когда температура была выше среднего: " + countDay);

        consolT.close();
    }


    public static double averageTemperature(double[] arr) {
        double sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum / arr.length;
    }
}
