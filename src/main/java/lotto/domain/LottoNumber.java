package lotto.domain;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public record LottoNumber(int value) implements Comparable<LottoNumber> {

    public static final int MIN = 1;
    public static final int MAX = 45;

    private static final Map<Integer, LottoNumber> CACHE = IntStream.rangeClosed(MIN, MAX)
            .mapToObj(LottoNumber::new)
            .collect(Collectors.toUnmodifiableMap(LottoNumber::value, Function.identity()));

    public LottoNumber {
        validateRange(value);
    }

    public static LottoNumber of(int value) {
        validateRange(value);
        return CACHE.get(value);
    }

    private static void validateRange(int value) {
        if (value < MIN || value > MAX) {
            throw new IllegalArgumentException("Lotto number must be between " + MIN + " and " + MAX + ".");
        }
    }

    @Override
    public int compareTo(LottoNumber other) {
        return Integer.compare(value, other.value);
    }
}
