package practicalWork_3.task2;

//2.Пользователь вводит слова по одному, пока не введёт stop (само stop в список не добавляется). Выведи:
//сколько всего слов введено;
//только слова длиннее 4 символов, каждое с новой строки.
//Пример: кот, собака, дом, программа, stop → Всего: 4, затем собака, программа

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Введите слова(для завершения введите stop): ");
        Scanner consolWord = new Scanner(System.in);
        List<String> words = new ArrayList<>();
        String word = consolWord.nextLine();

        while (!word.equals("stop")) {
            words.add(word);
            word = consolWord.nextLine();
        }

        System.out.println(words.size());

        for (String w : words) {
            if (w.length() > 4) {
                System.out.println(w);
            }
        }
    }
}