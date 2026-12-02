package lotto.domain;

public class PurchaseAmount {

    private static final Money LOTTO_PRICE = new Money(Lotto.PRICE);

    private final Money amount;

    public PurchaseAmount(int amount) {
        validateAmount(amount);
        this.amount = new Money(amount);
    }

    private static void validateAmount(int amount) {
        if (amount <= 0 || amount % Lotto.PRICE != 0) {
            throw new RuntimeException("구입 금액 단위 오류");
        }
    }

    public int lottoCount() {
        return (int) amount.divide(LOTTO_PRICE);
    }
}
