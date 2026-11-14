package practicaWork_4.task5;

//5.Необходимо разработать простую программу для конвертации валют.
//Программа должна:
//Запросить у пользователя сумму в евро (double).
//Предложить выбрать валюту для конвертации:
//D — доллары.
//P — фунты стерлингов.
//Y — японские иены.
//В зависимости от выбранного символа выполнить конвертацию.
//Если пользователь ввёл неизвестный символ, вывести сообщение об ошибке.
//После конвертации вывести результат с двумя знаками после запятой.
//Предусмотреть возможность повторной конвертации, пока пользователь не выберет выход из программы.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Конвертер валют");
        Scanner consol = new Scanner(System.in);
        // double number = consol.nextDouble();

        while (true) {
            System.out.println("Что конвертируем: ");
            double number = consol.nextDouble();
            consol.nextLine();
            System.out.println("------------------------------");
            System.out.println("Во что конвертируем:");
            System.out.println("------------------------------");
            System.out.println("D - доллары");
            System.out.println("P - фунты стерлингов");
            System.out.println("Y - японские иены");
            System.out.println("E - выход из программы");
            System.out.println("------------------------------");
            char choice = consol.nextLine().charAt(0);
            if (choice == 'E' || choice == 'e') {
                System.out.println("**** Программа завершена ****");
                break;
            }

            double exchangeRate = 0;
            String s = null;
            switch (choice) {
                case 'D':
                    System.out.println("Конвертируем в доллар");
                    s = "USD";
                    exchangeRate = 0.9073;
                    break;
                case 'P':
                    System.out.println("Конвертируем в фунт стерлинга");
                    s = "GBP";
                    exchangeRate = 0.7569;
                    break;
                case 'Y':
                    System.out.println("Конвертируем в японскую йену");
                    s = "JPY";
                    exchangeRate = 159.69;
                    break;
                default:
                    System.out.println("Error! Неизвестный символ");
            }

            System.out.println(number + " евро" + " = " + (Math.round((number * exchangeRate) * 100) / 100.0) + " " + s);
            System.out.println("****************************");

        }
        consol.close();
    }
}
