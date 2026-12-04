package lotto.domain;

public class PurchaseAmount {

    private final Money amount;

    public PurchaseAmount(int amount) {
        this(new Money(amount));
    }

    public PurchaseAmount(Money amount) {
        validateAmount(amount);
        this.amount = amount;
    }

    private static void validateAmount(Money amount) {
        if (amount.isLessThan(Lotto.PRICE) || !amount.isDivisibleBy(Lotto.PRICE)) {
            throw new RuntimeException("구입 금액 단위 오류");
        }
    }

    public Money getAmount() {
        return amount;
    }

    public int lottoCount() {
        return (int) amount.divide(Lotto.PRICE);
    }
}
