package lotto.domain;

public class PurchaseCount {

    private static final Money LOTTO_PRICE = new Money(1000);

    private final int count;

    public PurchaseCount(Money money) {
        if (money.isLessThan(LOTTO_PRICE)) {
            throw new IllegalArgumentException("구입 금액은 " + LOTTO_PRICE + "원 이상이어야 합니다: " + money);
        }
        this.count = money.divideBy(LOTTO_PRICE);
    }

    public int getCount() {
        return count;
    }

    public Money money() {
        return LOTTO_PRICE.multiplyBy(count);
    }
}
