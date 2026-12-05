package domain;

public class Money {

    private final int value;

    private Money(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("금액은 0원 이상이어야 한다.");
        }
        this.value = value;
    }

    public static Money forPurchase(int value) {
        if (value < Lotto.PRICE) {
            throw new IllegalArgumentException("구입 금액은 1000원 이상이어야 한다.");
        }
        return new Money(value);
    }

    public static Money priceOf(LottoCount count) {
        return new Money(count.value() * Lotto.PRICE);
    }

    public Money spend(Money other) {
        return new Money(value - other.value);
    }

    public LottoCount ticketCount() {
        return new LottoCount(value / Lotto.PRICE);
    }

    public double profitRate(long totalPrize) {
        return (double) totalPrize / value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Money)) {
            return false;
        }
        Money that = (Money) o;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }
}