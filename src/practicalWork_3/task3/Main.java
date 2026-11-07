package practicalWork_3.task3;

//3.Напиши метод void printRectangle(int width, int height, char symbol), который печатает прямоугольник из символа symbol.
// В main считай все три значения с клавиатуры и вызови метод.
//Пример: 5, 3, # →
//#####
//#####
//#####

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Введите ширину прямоугольника: ");
        Scanner console = new Scanner(System.in);
        int width = console.nextInt();
        System.out.println("Введите высоту прямоугольника: ");
        int height = console.nextInt();
        System.out.println("Введите символ: ");
        char symbol = console.next().charAt(0);
        printRectangle(width, height, symbol);
    }

    static void printRectangle(int width, int height, char symbol) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(symbol);
            }
            System.out.println();
        }
    }
}