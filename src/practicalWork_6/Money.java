package practicalWork_6;

public record Money(long amount, String currency) {
    public Money {
        if(amount<0){
            throw new IllegalArgumentException("amount не может быть меньше нуля");
        }
        if(currency==null || currency.isBlank()){
            throw new IllegalArgumentException("currency не может быть пустым");
        }
    }
    public Money add(Money other){
        if(other==null){
            throw new IllegalArgumentException("other не может быть null");
        }
        if(!this.currency.equals(other.currency)){
            throw new IllegalArgumentException("Несоответствующая валюта");
        }
        return new Money(this.amount+other.amount(),this.currency);
    }
    public static Money of(long amount){
        return new Money(amount,"RUB");
    }
    @Override
    public  String toString(){
        return amount+" "+currency;
    }
}
