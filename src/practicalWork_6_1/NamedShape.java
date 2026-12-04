package practicalWork_6_1;

public abstract class NamedShape implements Shape {
    private final String name;

    protected NamedShape(String name){
        if(name==null || name.isBlank()){
            throw new IllegalArgumentException("name не может быть пустым");
        }
        this.name=name;
    }
    public String name(){
        return name;
    }
    public  String describe(){
        return String.format("%s: area=%.2f, perimeter=%.2f", name, area(),perimeter());
    }
    @Override
    public String toString(){
        return describe();
    }
}
