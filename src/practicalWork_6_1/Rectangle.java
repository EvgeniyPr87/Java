package practicalWork_6_1;

public class Rectangle extends NamedShape {
    private final double with;
    private final double height;

    public Rectangle(String name, double with, double height){
        super(name);
        if(with<=0){
            throw new IllegalArgumentException("with не может быть меньше либо равным 0");
        }
        if(height<=0){
            throw new IllegalArgumentException("height не может быть меньше либо равным 0");
        }

        this.with=with;
        this.height=height;
    }

    public double width(){
        return with;
    }
    public double height(){
        return height;
    }

    @Override
    public double area(){
        return with*height;
    }

    @Override
    public double perimeter(){
        return 2*(with+height);
    }
}
