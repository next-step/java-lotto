package lotto.domain;

public class PurchaseAmount {

    private final int amount;

    public PurchaseAmount(int amount) {
        validateAmount(amount);
        this.amount = amount;
    }

    private static void validateAmount(int amount) {
        if (amount <= 0 || amount % Lotto.PRICE != 0) {
            throw new RuntimeException("구입 금액 단위 오류");
        }
    }

    public int lottoCount() {
        return amount / Lotto.PRICE;
    }
}
