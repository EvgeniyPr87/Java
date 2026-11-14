package practicaWork_4.task3;

//3.В компании необходимо рассчитать премии сотрудников на основании их результатов работы.
//Программа должна:
//Запросить количество сотрудников.
//Создать массив для хранения их зарплат (double).
//Для каждого сотрудника запросить зарплату и количество выполненных задач.
//Если сотрудник выполнил более 50 задач, его премия составляет 15% от зарплаты.
//Если выполнил от 30 до 50 задач включительно — 10%.
//Если выполнил менее 30 задач — премия не начисляется.
//Вывести зарплату каждого сотрудника с учётом премии.
//В конце вывести общую сумму всех выплаченных премий.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Введите количество сотрудников: ");
        Scanner consol = new Scanner(System.in);
        int numberEmployees = consol.nextInt();

        double[] salarys = new double[numberEmployees];
        int[] tasks = new int[numberEmployees];

        for (int i = 0; i < numberEmployees; i++) {
            System.out.println("Сотрудник " + (i + 1) + ": ");
            System.out.print("Зарплата: ");
            salarys[i] = consol.nextDouble();
            System.out.print("Количество задач: ");
            tasks[i] = consol.nextInt();
        }

        System.out.println("-------------------------------------------");
        double sumBonus = 0;

        for (int i = 0; i < numberEmployees; i++) {
            double bonusP = bonusPercent(tasks[i]);
            double bonus = salarys[i] * bonusP;
            double result = salarys[i] + bonus;
            sumBonus += bonus;

            System.out.println("Сотрудник " + (i + 1) + " " + "Зарпплата: " + result);

        }
        System.out.println("Общая сумма премий: " + sumBonus);
        consol.close();

    }

    public static double bonusPercent(int tasks) {
        if (tasks > 50) {
            return 0.15;
        } else if (tasks >= 30) {
            return 0.10;
        } else {
            return 0.0;
        }
    }
}
