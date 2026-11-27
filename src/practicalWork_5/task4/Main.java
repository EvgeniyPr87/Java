package practicalWork_5.task4;

//4.Программа запрашивает расстояние в км и время в минутах. Оба значения читай строкой через nextLine() и переводи в
// int через Integer.parseInt. Скорость в км/ч считается как distance * 60 / minutes. Нужны два catch:
//NumberFormatException → «Введи число цифрами»;
//ArithmeticException → «Время не может быть нулём».
//Весь ввод и расчёт обёрнуты в цикл: пока расчёт не удался, программа спрашивает заново. При успехе выведи результат
// и выйди из цикла через break.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Расстояние (км): ");
                String distances = scanner.nextLine();
                int distance = Integer.parseInt(distances);

                System.out.print("Время (мин): ");
                String minutesS = scanner.nextLine();
                int minutes = Integer.parseInt(minutesS);

                int speed = distance * 60 / minutes;
                System.out.println("Скорость: " + speed + " км/ч");
                break;
            } catch (NumberFormatException e) {
                System.out.println("Введи число цифрами");
            } catch (ArithmeticException e) {
                System.out.println("Время не может быть нулём");
            }
        }
        scanner.close();
    }
}

