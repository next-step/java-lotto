package lotto.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private static final int RATE_SCALE = 100;

    private final Map<Prize, Integer> counts;
    private final Money purchaseAmount;

    public LottoResult(List<Lotto> lottos, Lotto winningLotto, Money purchaseAmount) {
        this.counts = initializeCounts();
        this.purchaseAmount = purchaseAmount;
        for (Lotto lotto : lottos) {
            Prize prize = Prize.fromCount(winningLotto.matchCount(lotto));
            counts.put(prize, counts.get(prize) + 1);
        }
    }

    public int countOf(Prize prize) {
        return counts.get(prize);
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

    private Map<Prize, Integer> initializeCounts() {
        Map<Prize, Integer> counts = new HashMap<>();
        for (Prize prize : Prize.values()) {
            counts.put(prize, 0);
        }
        return counts;
    }
}
