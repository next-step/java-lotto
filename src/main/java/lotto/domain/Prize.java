package lotto.domain;

import java.util.Arrays;

public enum Prize {
    FIRST(6, false, new Money(2000000000)),
    SECOND_WITH_BONUS(5, true, new Money(30000000)),
    SECOND(5, false, new Money(1500000)),
    THIRD(4, false, new Money(50000)),
    FOURTH(3, false, new Money(5000)),
    NONE(0, false, new Money(0));

    private final int count;
    private final boolean bonusBall;
    private final Money money;

    Prize(int count, boolean bonusBall, Money money) {
        this.count = count;
        this.bonusBall = bonusBall;
        this.money = money;
    }

    public int getCount() {
        return count;
    }

    public Money getMoney() {
        return money;
    }

    public static Prize fromCount(int count, boolean matchBonus) {
        return Arrays.stream(values())
                .filter(prize -> prize.count == count)
                .filter(prize -> !prize.bonusBall || matchBonus)
                .findFirst()
                .orElse(NONE);
    }
}
