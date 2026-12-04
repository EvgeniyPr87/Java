package practicalWork_6_1;

public class Circle extends NamedShape{
    private final double radius;
    private final double PI=3.14;

    public Circle(String name, double radius){
        super( name);
        if(radius<=0){
            throw new IllegalArgumentException("radius должен быть больше 0");
        }
        this.radius=radius;
    }
    public double radius(){
        return radius;
    }

    @Override
    public double area(){
        return PI*radius*radius;
    }
    @Override
    public double perimeter(){
        return 2*PI*radius;
    }
}
