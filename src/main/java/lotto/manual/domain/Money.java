package lotto.manual.domain;

public final class Money {

    private final int amount;

    public Money(int amount) {
        this.amount = amount;
    }

    public int affordableLottoCount() {
        return Math.max(0, amount / Lotto.PRICE);
    }

    public Money subtract(long amountToSubtract) {
        if (amountToSubtract < 0 || amountToSubtract > Math.max(0, amount)) {
            throw new IllegalArgumentException("차감할 금액은 0원부터 남은 금액 사이여야 합니다.");
        }
        return new Money(amount - (int) amountToSubtract);
    }

    public void validateManualLottoCount(int manualCount) {
        int maxCount = affordableLottoCount();
        if (manualCount < 0 || manualCount > maxCount) {
            throw new IllegalArgumentException("수동 구매 장수는 0장부터 " + maxCount + "장까지 입력할 수 있습니다.");
        }
    }
}
