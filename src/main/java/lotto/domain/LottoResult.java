package lotto.domain;

import java.util.List;

public class LottoResult {

    private final List<Rank> ranks;

    public LottoResult(List<Rank> ranks) {
        validateNotEmpty(ranks);
        this.ranks = List.copyOf(ranks);
    }

    private static void validateNotEmpty(List<Rank> ranks) {
        if (ranks.isEmpty()) {
            throw new RuntimeException("등수 목록이 비어 있습니다.");
        }
    }

    public int countOf(Rank rank) {
        return (int) ranks.stream()
                .filter(p -> p == rank)
                .count();
    }

    public long totalPrize() {
        return ranks.stream()
                .mapToLong(Rank::getMoney)
                .sum();
    }

    public double profitRate() {
        double profitRate = (double) totalPrize() / purchaseAmount();
        return Math.floor(profitRate * 100) / 100;
    }

    private int purchaseAmount() {
        return ranks.size() * Lotto.PRICE;
    }
}
