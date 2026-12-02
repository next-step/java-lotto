package lotto.domain;

public class PurchaseAmount {

    private final int amount;
    private final int manualCount;

    public PurchaseAmount(int amount) {
        this(amount, 0);
    }

    public PurchaseAmount(int amount, int manualCount) {
        validatePurchaseAmount(amount, manualCount);
        this.amount = amount;
        this.manualCount = manualCount;
    }

    private static void validatePurchaseAmount(int amount, int manualCount) {
        if (amount <= 0 || amount % Lotto.PRICE != 0) {
            throw new RuntimeException("구입 금액 단위 오류");
        }
        if (manualCount < 0 || manualCount > amount / Lotto.PRICE) {
            throw new RuntimeException("수동 구매 장수는 0장 이상, 구입 장수 이하여야 합니다.");
        }
    }

    public int lottoCount() {
        return amount / Lotto.PRICE;
    }

    public int manualCount() {
        return manualCount;
    }

    public int autoCount() {
        return lottoCount() - manualCount;
    }
}
