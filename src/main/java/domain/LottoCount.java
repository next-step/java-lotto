package domain;

public class LottoCount {

    private final int value;

    public LottoCount(int value) {
        validate(value);
        this.value = value;
    }

    private static void validate(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("로또 수는 0 이상이어야 한다.");
        }
    }

    public LottoCount minus(LottoCount other) {
        if (other.value > value) {
            throw new IllegalArgumentException("구매 가능한 로또 수(" + value + "개)보다 많습니다.");
        }
        return new LottoCount(value - other.value);
    }

    public int value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LottoCount)) {
            return false;
        }
        LottoCount that = (LottoCount) o;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }
}
