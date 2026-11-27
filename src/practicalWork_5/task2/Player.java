package practicalWork_5.task2;

public class Player {
    public String name;
    public int hp;
    public int level;

    public Player(String name, int hp, int level){
        this.name=name;
        this.hp=hp;
        this.level=level;
    }
    public Player(String name){
        this(name,100,1);
    }
    public Player(){
        this("Новичек");
    }
    public void takeHit(int damage){
        hp-=damage;
        if(hp<0){
            hp=0;
        }
    }
}
