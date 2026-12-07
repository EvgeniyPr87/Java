package practicalWork_7.task2;

//2.Считать с клавиатуры N слов в цикле, добавляя каждое в ArrayList<String>.
// Создать HashSet<String> из этого списка (new HashSet<>(list)) и вывести его размер в сравнении с
// размером исходного списка — так наглядно видно, сколько было повторов. Вывести сами уникальные слова из Set.

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<String> words=new ArrayList<>();
        Scanner scanner=new Scanner(System.in);
        System.out.println("Введите количество слов: ");
        int N=scanner.nextInt();
        System.out.println("Вводите слова: ");
        for(int i=0; i<=N; i++){
            String word=scanner.nextLine().trim();
            words.add(word);
        }
        for(String s:words){
            System.out.println(s);
        }

        HashSet<String> hashWord=new HashSet<>(words);

        System.out.println("Список уникальных слов: ");
        System.out.println("------------------------");
        for(String se:hashWord){
            System.out.println(se);
        }
        System.out.println("------------------------");
        System.out.println("Количество дубликатов в введеном списке: "+(words.size()-hashWord.size()));
        scanner.close();
    }
}
