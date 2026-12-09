package lotto.manual.domain;

import java.util.List;
import java.util.stream.IntStream;

public final class LottoNumber {

    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 45;
    private static final List<LottoNumber> NUMBERS = IntStream.rangeClosed(MIN_VALUE, MAX_VALUE)
        .mapToObj(LottoNumber::new)
        .toList();

    private final int value;

    private LottoNumber(int value) {
        this.value = value;
    }

    public static LottoNumber of(int value) {
        if (value < MIN_VALUE || value > MAX_VALUE) {
            throw new IllegalArgumentException("로또 번호는 1 이상 45 이하의 숫자만 입력 가능합니다.");
        }
        return NUMBERS.get(value - MIN_VALUE);
    }

    public static List<LottoNumber> all() {
        return NUMBERS;
    }

    public int value() {
        return value;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof LottoNumber number && value == number.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }

    @Override
    public String toString() {
        return "LottoNumber[value=" + value + "]";
    }
}
