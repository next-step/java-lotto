package lotto.domain;

public record LottoNumber(int value) implements Comparable<LottoNumber> {

    public static final int MIN = 1;
    public static final int MAX = 45;

    public LottoNumber {
        if (value < MIN || value > MAX) {
            throw new IllegalArgumentException("Lotto number must be between " + MIN + " and " + MAX + ".");
        }
    }

    @Override
    public int compareTo(LottoNumber other) {
        return Integer.compare(value, other.value);
    }
}
