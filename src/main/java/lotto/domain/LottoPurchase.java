package lotto.domain;

public class LottoPurchase {

    private final PurchaseAmount purchaseAmount;
    private final ManualLottoCount manualLottoCount;

    public LottoPurchase(PurchaseAmount purchaseAmount, ManualLottoCount manualLottoCount) {
        validateManualLottoCount(purchaseAmount, manualLottoCount);
        this.purchaseAmount = purchaseAmount;
        this.manualLottoCount = manualLottoCount;
    }

    public int getManualLottoCount() {
        return manualLottoCount.value();
    }

    public int getAutoLottoCount() {
        return purchaseAmount.getLottoCount() - manualLottoCount.value();
    }

    private void validateManualLottoCount(PurchaseAmount purchaseAmount, ManualLottoCount manualLottoCount) {
        if (manualLottoCount.value() > purchaseAmount.getLottoCount()) {
            throw new IllegalArgumentException(
                    "Manual lotto count must not exceed " + purchaseAmount.getLottoCount() + ".");
        }
    }
}
