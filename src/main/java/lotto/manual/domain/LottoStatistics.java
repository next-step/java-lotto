package lotto.manual.domain;

import java.util.Map;

public final class LottoStatistics {

    private final Map<LottoRank, Integer> statistics;
    private final int purchaseAmount;

    public LottoStatistics(Map<LottoRank, Integer> statistics, int purchaseAmount) {
        this.statistics = Map.copyOf(statistics);
        this.purchaseAmount = purchaseAmount;
    }

    public int count(LottoRank rank) {
        return statistics.getOrDefault(rank, 0);
    }

    public double returnRate() {
        if (purchaseAmount == 0) {
            return 0.0;
        }

        long totalPrize = statistics.entrySet().stream()
            .mapToLong(entry -> (long) entry.getKey().getWinningPrice() * entry.getValue())
            .sum();
        return (double) totalPrize / purchaseAmount;
    }
}
