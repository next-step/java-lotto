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
                .filter(rank::equals)
                .count();
    }

    public Money totalPrize() {
        return ranks.stream()
                .map(Rank::getMoney)
                .reduce(Money.ZERO, Money::plus);
    }

    public ProfitRate profitRate() {
        return new ProfitRate(totalPrize(), purchaseAmount());
    }

    private Money purchaseAmount() {
        return new Money((long) ranks.size() * Lotto.PRICE);
    }
}
