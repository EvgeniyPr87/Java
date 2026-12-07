package practicalWork_7.task1;

//1.Создать ArrayList<String> — список покупок. В цикле считывать с клавиатуры названия товаров,
// пока не будет введено слово "стоп" (сигнальное значение). После этого вывести весь список.
// Затем считать с клавиатуры название товара для удаления, удалить его из списка через remove()
// если такого товара нет — вывести "Товар не найден"), вывести итоговый список и его размер.

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        List<String> shoppingList = new ArrayList<>();
        System.out.println("Список покупок /для выхода введите стоп/: ");
        Scanner scanner = new Scanner(System.in);


        while (scanner.hasNextLine()) {
            String shop = scanner.nextLine().trim();
            if (shop.equalsIgnoreCase("стоп")) {
                break;
            }
            if (!shop.isEmpty()) {
                shoppingList.add(shop);
            }
        }
        System.out.println("Указанные покупки: ");
        System.out.println("-------------------------");
        for(String s:shoppingList){
            System.out.println(s);
        }
        System.out.println("--------------------------");
        System.out.println("Введите позицию для удаления: ");
        String shopDel =scanner.nextLine().toUpperCase().trim();

        boolean removed=shoppingList.remove(shopDel.toUpperCase());
        if(removed){
            System.out.println("Товар"+shopDel+"удален");
        }else{
            System.out.println("Товар"+shopDel+"в списке не найден");
        }

        System.out.println("Список после удаления ");
        System.out.println("---------------------");
        for(String s:shoppingList){
            System.out.println(s);
        }
        System.out.println("Размер списка "+ shoppingList.size());
        scanner.close();

    }
}
