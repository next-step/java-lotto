package lotto.domain;

import java.util.Map;

public class LottoResult {

    private static final int RATE_SCALE = 100;

    private final Map<Prize, Integer> counts;
    private final Money purchaseAmount;

    public LottoResult(Map<Prize, Integer> counts, Money purchaseAmount) {
        this.counts = Map.copyOf(counts);
        this.purchaseAmount = purchaseAmount;
    }

    public int countOf(Prize prize) {
        return counts.getOrDefault(prize, 0);
    }

    public Money totalPrize() {
        Money total = new Money(0);
        for (Prize prize : Prize.values()) {
            total = total.plus(prize.getMoney().multiplyBy(countOf(prize)));
        }
        return total;
    }

    public double profitRate() {
        double rate = totalPrize().ratio(purchaseAmount);
        return Math.floor(rate * RATE_SCALE) / RATE_SCALE;
    }
}
