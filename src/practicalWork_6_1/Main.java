package practicalWork_6_1;

//2.Создай интерфейс Shape с методами area() и perimeter().
//Реализуй его в классах Circle, Rectangle и Triangle.
//Поля сделай private final, а входные данные проверяй в конструкторах.
//Сделай абстрактный класс NamedShape implements Shape с полем name и общим методом describe(), чтобы фигуры наследовались от него.
//В main собери массив Shape[], пройди по нему в цикле и выведи описание, площадь и периметр каждой фигуры. Найди фигуру с наибольшей площадью.

public class Main {
    public static void main(String[] args) {
        Shape[] shapes={
                new Circle("Круг",5),
                new Rectangle("Прямоугольник",5,6),
                new Triangle("Треугольник",3,5,6),
                new Rectangle("Квадрат",4,4)
        };

        System.out.println("Фигуры");
        for(Shape s:shapes){
            if(s instanceof NamedShape ns){
                System.out.println(ns.describe());
            }else {
                System.out.printf("%s: area=%.2f, perimeter=%.2f", s.getClass().getSimpleName(),s.area(),s.perimeter());
            }
        }

        Shape max=shapes[0];
        for (Shape s:shapes){
            if(s.area()>max.area()){
                max=s;
            }
        }
        System.out.println("Наибольшая площадь: ");
        if(max instanceof NamedShape ns){
            System.out.println(ns.describe());
        }else {
            System.out.printf("%s: area=%.2f, perimeter=%.2f", max.getClass().getSimpleName(),max,max.perimeter());
        }
    }
}
