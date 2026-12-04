package practicalWork_6;

//1.Создай record Money(long amount, String currency).
//
//В компактном конструкторе проверь, что amount >= 0, а currency не null и не пустая (иначе IllegalArgumentException).
//Добавь метод add(Money other), который возвращает новый Money. При разных валютах бросай исключение.
//Добавь статический метод of(long amount) для рублей.
//В main покажи работу toString(), equals() и hashCode().



public class Main {
    public static void main(String[] args) {

        Money money=new Money(250,"USD");
        Money money1=new Money(300, "USD");
        Money money2=Money.of(150);
        Money money3=Money.of(200);


        System.out.println(money.toString());
        System.out.println(money1.toString());
        System.out.println(money2.toString());



        System.out.println(money2.equals(money3));

        System.out.println(money.hashCode());
        System.out.println(money1.hashCode());
        System.out.println(money2.hashCode());
        System.out.println(money3.hashCode());
    }
}
