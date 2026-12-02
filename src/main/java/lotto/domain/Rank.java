package lotto.domain;

import java.util.Arrays;

public enum Rank {
    MISS(0, 0),
    FIFTH(3, 5_000),
    FOURTH(4, 50_000),
    THIRD(5, 1_500_000),
    SECOND(5, 30_000_000),
    FIRST(6, 2_000_000_000);

    private final int matchCount;
    private final Money money;

    Rank(int matchCount, long money) {
        this.matchCount = matchCount;
        this.money = new Money(money);
    }

    public static Rank from(int matchCount, boolean matchBonus) {
        if (isSecond(matchCount, matchBonus)) {
            return SECOND;
        }
        return Arrays.stream(values())
                .filter(rank -> rank != SECOND)
                .filter(rank -> rank.matchCount == matchCount)
                .findFirst()
                .orElse(MISS);
    }

    private static boolean isSecond(int matchCount, boolean matchBonus) {
        return matchBonus && matchCount == SECOND.matchCount;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public Money getMoney() {
        return money;
    }
}
