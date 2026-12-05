package practicalWork_6_2;

import practicalWork_6.Money;

public record Product(String name, Money price) {
    public Product {
        if (name==null || name.isBlank()){
            throw new IllegalArgumentException("поле name не может быть пустым");
        }
        if(price==null){
            throw new IllegalArgumentException("Цена не может быть null");
        }
    }
}
