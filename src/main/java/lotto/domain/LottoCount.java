package lotto.domain;

public class LottoCount {

    private final int manualCount;

    public LottoCount(PurchaseAmount purchaseAmount, int manualCount) {
        this(purchaseAmount.lottoCount(), manualCount);
    }

    public LottoCount(int totalCount, int manualCount) {
        validateManualCount(totalCount, manualCount);
        this.manualCount = manualCount;
    }

    private static void validateManualCount(int totalCount, int manualCount) {
        if (manualCount < 0 || manualCount > totalCount) {
            throw new RuntimeException("수동 구매 장수는 0장 이상, 구입 장수 이하여야 합니다.");
        }
    }

    public int manualCount() {
        return manualCount;
    }
}
