package lotto.domain;

import java.util.Arrays;

public enum Prize {
    FIRST(6, new Money(2000000000)),
    SECOND(5, new Money(1500000)),
    THIRD(4, new Money(50000)),
    FOURTH(3, new Money(5000)),
    NONE(0, new Money(0));

    private final int count;
    private final Money money;

    Prize(int count, Money money) {
        this.count = count;
        this.money = money;
    }

    public int getCount() {
        return count;
    }

    public Money getMoney() {
        return money;
    }

    public static Prize fromCount(int count) {
        return Arrays.stream(values())
                .filter(prize -> prize.count == count)
                .findFirst()
                .orElse(NONE);
    }
}
