package practicalWork_5.task1;

//1.Создай class Planet с полями String name, int diameterKm, boolean hasAtmosphere и одним конструктором, который задаёт все три.
// Геттеров и сеттеров нет, поля читаются и меняются напрямую.
//В main:
//создай массив из трёх планет: Земля (12742, true), Марс (6779, true), Юпитер (139820, true);
//выведи данные каждой планеты циклом, обращаясь к полям через точку;
//найди самую большую планету и выведи её название;
//присвой Марсу hasAtmosphere = false прямым обращением и выведи его снова;
//выведи объект через println(planets[0]).


public class Main {
    public static void main(String[] args) {

        Planet[] planets = {
                new Planet("Земля", 12742, true),
                new Planet("Марс", 6779, true),
                new Planet("Юпитер", 139820, true)

        };

        for (Planet p : planets) {
            System.out.println("Планета: " + p.name + " Диаметр(км): " + p.diameterKm + " атмосфера: " + p.hasAtmosphere);
        }

        Planet largest = planets[0];
        for (Planet p : planets) {
            if (p.diameterKm > largest.diameterKm) {
                largest = p;
            }
        }
        System.out.println("Самая большая планета: " + largest.name);

        planets[1].hasAtmosphere = false;
        System.out.println(planets[1].name + "Диаметр: " + planets[1].diameterKm + " Атмосфера: " + planets[1].hasAtmosphere);

        System.out.println((planets[0]));
    }

}
