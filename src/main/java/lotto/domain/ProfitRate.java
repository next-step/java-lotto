package lotto.domain;

public class ProfitRate {

    private static final double BREAK_EVEN_RATE = 1;
    private static final int DECIMAL_SCALE = 100;

    private final double rate;

    public ProfitRate(Money totalPrize, Money purchaseAmount) {
        this.rate = floorToTwoDecimals(totalPrize.divide(purchaseAmount));
    }

    private static double floorToTwoDecimals(double rate) {
        return Math.floor(rate * DECIMAL_SCALE) / DECIMAL_SCALE;
    }

    public boolean isLoss() {
        return rate < BREAK_EVEN_RATE;
    }

    public double getRate() {
        return rate;
    }
}
