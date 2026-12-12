package practicalWork_7.task3;

//3.Создать ArrayList<Integer> из чисел от 1 до 10. Задача в два этапа:
//Написать код, который в цикле for-each пытается удалить из списка все чётные числа через list.remove(number)
// прямо во время перебора — и убедиться, что программа падает с ConcurrentModificationException

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Integer> numbers=new ArrayList<>();
        for(int i=1; i<=10; i++){
            numbers.add(i);
        }
        System.out.println("Исходный список: "+numbers);

        try {
            for(Integer number:numbers){
                if(number%2==0){
                    numbers.remove(number);
                }
                System.out.println("Список после удаления: "+numbers);
            }

        }catch (ConcurrentModificationException e){
            System.out.println("Ошибка ConcurrentModificationException "+e.getMessage());
        }
        Iterator<Integer> it =numbers.iterator();
        while (it.hasNext()){
            Integer number = it.next();
            if(number %2==0){
                it.remove();
            }
        }
        System.out.println("Список после безопасного удаления через итератор: "+numbers);


    }
}
