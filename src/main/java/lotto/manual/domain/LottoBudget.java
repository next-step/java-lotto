package lotto.manual.domain;

public final class LottoBudget {

    private final int paymentAmount;

    public LottoBudget(int paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public int affordableCount() {
        return Math.max(0, paymentAmount / Lotto.PRICE);
    }
}
