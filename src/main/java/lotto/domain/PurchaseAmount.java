package lotto.domain;

public class PurchaseAmount {

    public static final int LOTTO_PRICE = 1_000;

    private final int amount;

    public PurchaseAmount(int amount) {
        if (amount < LOTTO_PRICE) {
            throw new IllegalArgumentException("Purchase amount must be at least " + LOTTO_PRICE + ".");
        }
        this.amount = amount;
    }

    public int getLottoCount() {
        return amount / LOTTO_PRICE;
    }

    public int getAutoLottoCount(ManualLottoCount manualLottoCount) {
        validateManualLottoCount(manualLottoCount);
        return getLottoCount() - manualLottoCount.value();
    }

    private void validateManualLottoCount(ManualLottoCount manualLottoCount) {
        if (manualLottoCount.value() > getLottoCount()) {
            throw new IllegalArgumentException("Manual lotto count must not exceed " + getLottoCount() + ".");
        }
    }

    public int getSpentAmount() {
        return getLottoCount() * LOTTO_PRICE;
    }
}
