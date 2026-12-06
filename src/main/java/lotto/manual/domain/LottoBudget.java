package lotto.manual.domain;

public final class LottoBudget {

    private final int paymentAmount;

    public LottoBudget(int paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public int affordableCount() {
        return Math.max(0, paymentAmount / LottoPrice.DEFAULT.value());
    }

    public void validateManualCount(int manualCount) {
        int maxCount = affordableCount();
        if (manualCount < 0 || manualCount > maxCount) {
            throw new IllegalArgumentException("수동 구매 장수는 0장부터 " + maxCount + "장까지 입력할 수 있습니다.");
        }
    }
}
