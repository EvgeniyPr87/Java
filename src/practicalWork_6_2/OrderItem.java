package practicalWork_6_2;

import practicalWork_6.Money;

public record OrderItem(Product product, int quantity) {
    public OrderItem {
        if (product==null){
            throw new IllegalArgumentException("product не может быть null");
        }
        if(quantity<0){
            throw new IllegalArgumentException("Количество не может быть отрицательным");
        }
    }
    public Money total(){
        return new Money(product.price().amount()*quantity, product.price().currency());

    }
}
