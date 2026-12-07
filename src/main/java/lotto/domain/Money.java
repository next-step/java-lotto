package lotto.domain;

import java.util.Objects;

public class Money {

    private final long amount;

    public Money(long amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("금액은 0원 이상이어야 합니다: " + amount);
        }
        this.amount = amount;
    }

    public Money plus(Money money) {
        return new Money(amount + money.amount);
    }

    public int divideBy(Money unit) {
        return (int) (amount / unit.amount);
    }

    public Money minus(Money money) {
        return new Money(amount - money.amount);
    }

    public Money multiplyBy(int multiplier) {
        return new Money(amount * multiplier);
    }

    public double ratio(Money other) {
        return (double) amount / other.amount;
    }

    public boolean isLessThan(Money other) {
        return amount < other.amount;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Money money)) {
            return false;
        }
        return amount == money.amount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount);
    }

    @Override
    public String toString() {
        return String.valueOf(amount);
    }
}
