package practicalWork_6_2;

import practicalWork_6.Money;

public record PercentDiscount(int  percent) implements Discount {
    public PercentDiscount {
        if(percent<0 || percent>100){
            throw  new IllegalArgumentException("percent может быть в пределах от 0...100");
        }
    }
    @Override
    public Money apply(Money total){
        if(total==null){
            throw new IllegalArgumentException("total не может быть null");
        }
        long discounted=total.amount()*(100-percent)/100;
        return new Money(discounted, total.currency());
    }
}
