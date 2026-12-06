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

    public void validateManualCount(int manualCount) {
        if (manualCount < 0) {
            throw new IllegalArgumentException("수동 로또 수는 0장 이상이어야 합니다: " + manualCount);
        }
        if (manualCount > count) {
            throw new IllegalArgumentException("수동 로또는 " + count + "장을 넘을 수 없습니다: " + manualCount);
        }
    }

    public int countOfAuto(int manualCount) {
        validateManualCount(manualCount);
        return count - manualCount;
    }

    public Money money() {
        return LOTTO_PRICE.multiplyBy(count);
    }
}
