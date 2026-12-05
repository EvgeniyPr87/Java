package practicalWork_6_2;

import practicalWork_6.Money;

public class FixedDiscount implements Discount {
    private final Money amount;

    public FixedDiscount(Money amount) {
        if (amount == null) {
            throw new IllegalArgumentException("amount не может быть null");
        }
        if (amount.amount() < 0) {
            throw new IllegalArgumentException(" discount amount не может быть отрицательным");
        }
        this.amount = amount;
    }

    public Money amount() {
        return amount;
    }

    @Override
    public Money apply(Money total) {
        if (total == null) {
            throw new IllegalArgumentException("total не может быть null");
        }
        if (!total.currency().equals(amount.currency())) {
            throw new IllegalArgumentException("Не соответствие валют ");
        }
        long result = Math.max(0, total.amount() - amount.amount());
        return new Money(result, total.currency());
    }
}
