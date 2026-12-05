package practicalWork_6_2;

import practicalWork_6.Money;

public class Order {
    private final OrderItem[] items;
    private int size;

    public Order(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity должен быть больше 0");
        }
        this.items = new OrderItem[capacity];
        this.size = 0;
    }

    public void addItem(OrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException("item не должен быть null");
        }
        if (size >= items.length) {
            throw new IllegalStateException("Заказ полон");
        }
        items[size++] = item;
    }

    public int size() {
        return size;
    }

    public Money total() {
        if (size == 0) {
            return Money.of(0);
        }
        Money sum = items[0].total();
        for (int i = 1; i < size; i++) {
            sum = sum.add(items[i].total());
        }
        return sum;
    }
    public Money finalPrice(Discount discount) {
        if (discount == null) {
            throw new IllegalArgumentException("discount не может быть null");
        }
        return discount.apply(total());
    }
}

