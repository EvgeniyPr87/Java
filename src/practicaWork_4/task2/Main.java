package practicaWork_4.task2;


//2.Необходимо написать программу, которая:
//Подсчитывает количество букв А в тексте.
//Подсчитывает количество пробелов.
//Подсчитывает количество цифр.
//Определяет количество символов в верхнем регистре.
//Определяет, есть ли в тексте хотя бы один символ !
//Выводит полученную статистику.
//Дополнительное условие: подсчёт каждого типа символов реализовать отдельным методом.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Введите строку: ");
        Scanner consolString = new Scanner(System.in);
        String string = consolString.nextLine();

        System.out.println("Количество букв А в тексте:" + countA(string));
        System.out.println("Количество пробелов:" + countSpacing(string));
        System.out.println("Количество цифр: " + countDigit(string));
        System.out.println("Количество символов в верхнем регистре: " + countUppercase(string));
        System.out.println("Есть ли в тексте хотя бы один символ !" + hasExclamation(string));
        consolString.close();
    }

    public static int countA(String s) {

        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'А' || c == 'а') {
                count++;
            }
        }
        return count;
    }


    public static int countSpacing(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') {
                count++;
            }
        }
        return count;
    }

    public static int countDigit(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9')
                count++;
        }
        return count;
    }


    public static int countUppercase(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isUpperCase(c)) {
                count++;
            }
        }
        return count;
    }


    public static boolean hasExclamation(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '!') {
                return true;
            }
        }
        return false;

    }

}
