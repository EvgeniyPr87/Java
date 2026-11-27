package practicalWork_5.task2;

//2.Создай class Player с полями String name, int hp, int level и тремя конструкторами:
//Player(String name, int hp, int level): основной;
//Player(String name): hp = 100, level = 1, вызывает основной через this(...);
//Player(): имя «Новичок», остальное как у предыдущего, вызывает второй через this(...).
//Добавь метод takeHit(int damage): отнимает урон от hp, но здоровье не опускается ниже 0.
//

public class Main {
    public static void main(String[] args) {
Player p1=new Player("Герой1", 180, 3);
Player p2=new Player("Герой2");
Player p3=new Player();

System.out.println("Игрок: "+p1.name+ " hp:"+p1.hp+" level: "+p1.level);
System.out.println("Игрок: "+p2.name+ " hp:"+p2.hp+" level: "+p2.level);
System.out.println("Игрок: "+p3.name+ " hp:"+p3.hp+" level: "+p3.level);

p1.takeHit(50);
System.out.println("Игрок: "+p1.name+ " hp:"+p1.hp+" level: "+p1.level);

    }


}
