package practicaWork_4.task4;

//4.Программа должна создать два массива:
//String[] — названия товаров.
//int[] — количество единиц каждого товара.
//Пользователь вводит информацию о 5 товарах.
//После этого программа должна:
//Вывести полный список товаров и их количество.
//Найти товар с наибольшим количеством единиц.+
//Найти товары, количество которых меньше 10.
//Запросить у пользователя название товара.+
//Выполнить поиск товара в массиве.+
//Если товар найден — вывести его количество.+
//Если товар не найден — вывести соответствующее сообщение.

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int quantitiProduct = 5;
        String[] productsNames = new String[quantitiProduct];
        int[] unitsProduct = new int[quantitiProduct];

        Scanner consolProduct = new Scanner(System.in);
        for (int i = 0; i < quantitiProduct; i++) {
            System.out.print("Товар позии " + (i + 1) + ":");
            productsNames[i] = consolProduct.nextLine();
            System.out.print("Количество: ");
            unitsProduct[i] = consolProduct.nextInt();
            consolProduct.nextLine();
        }

        System.out.println("--------------------------------------------");
        System.out.println("Список товаров");
        printProducts(productsNames, unitsProduct, quantitiProduct);
        System.out.println("Товар с максимальным количеством: " + maxUnits(productsNames, unitsProduct, quantitiProduct));
        System.out.println("Товар с количеством менее 10: " + productsIsLess10(productsNames, unitsProduct, quantitiProduct));

        System.out.println("Введите название товара для поиска: ");
        consolProduct.nextLine();
        consolProduct.nextLine();
        String nameFind = consolProduct.nextLine();


        int amountProduct = find(productsNames, unitsProduct, quantitiProduct, nameFind);
        System.out.println(amountProduct == -1 ? "Товар не найден" : "Товар найден, его количество: " + amountProduct + " шт");

        consolProduct.close();

    }

    public static void printProducts(String[] s, int[] n, int num) {
        for (int i = 0; i < num; i++) {
            System.out.println("[" + (i + 1) + "] " + s[i] + " -" + n[i] + " шт");
        }
            System.out.println("-------------------------------------------");
    }

    public static String maxUnits(String[] s, int[] n, int num) {
        int maxIndex = 0;
        for (int i = 1; i < num; i++) {
            if (n[i] > n[maxIndex]) {
                maxIndex = i;
            }
        }
        return s[maxIndex];
    }

    public static int find(String[] s, int[] n, int num, String name) {
        for (int i = 0; i < num; i++) {
            if (s[i].equalsIgnoreCase(name)) {
                return n[i];
            }
        }
        return -1;
    }

    public static List<String> productsIsLess10(String[] s, int[] n, int num) {
        List<String> productsB = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            if (n[i] < 10) {
                productsB.add(s[i]);
            }
        }
        return productsB;
    }


}
