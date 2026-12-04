package lotto.domain;

public class Money {

    public static final Money ZERO = new Money(0);

    private final long value;

    public Money(long value) {
        validateNotNegative(value);
        this.value = value;
    }

    private static void validateNotNegative(long value) {
        if (value < 0) {
            throw new RuntimeException("금액은 0 이상이어야 합니다.");
        }
    }

    public Money plus(Money other) {
        return new Money(value + other.value);
    }

    public Money minus(Money other) {
        return new Money(value - other.value);
    }

    public double divide(Money other) {
        return (double) value / other.value;
    }

    public Money times(int count) {
        return new Money(value * count);
    }

    public boolean isLessThan(Money other) {
        return value < other.value;
    }

    public boolean isDivisibleBy(Money other) {
        return value % other.value == 0;
    }

    @Override
    public boolean equals(Object other) {
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Money that = (Money) other;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
