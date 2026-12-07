package lotto.domain;

public class Purchase {

    private final Money money;

    public Purchase(Money money) {
        if (money.isLessThan(Lotto.PRICE)) {
            throw new IllegalArgumentException("구입 금액은 " + Lotto.PRICE + "원 이상이어야 합니다: " + money);
        }
        this.money = money;
    }

    public Money money() {
        return money;
    }

    public void validateManualCount(int manualCount) {
        if (manualCount < 0) {
            throw new IllegalArgumentException("수동 로또 수는 0장 이상이어야 합니다: " + manualCount);
        }
        if (manualCount > count()) {
            throw new IllegalArgumentException("수동 로또는 " + count() + "장을 넘을 수 없습니다: " + manualCount);
        }
    }

    private int count() {
        return money.divideBy(Lotto.PRICE);
    }
}
