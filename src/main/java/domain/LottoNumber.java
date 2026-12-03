package domain;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class LottoNumber {

    public static final int MIN = 1;
    public static final int MAX = 45;
    private static final Map<Integer, LottoNumber> CACHE = createCache();

    private final int value;

    private LottoNumber(int value) {
        this.value = value;
    }

    private static Map<Integer, LottoNumber> createCache() {
        Map<Integer, LottoNumber> cache = new HashMap<>();
        for (int i = MIN; i <= MAX; i++) {
            cache.put(i, new LottoNumber(i));
        }
        return cache;
    }

    public static LottoNumber valueOf(int value) {
        LottoNumber number = CACHE.get(value);
        if (number == null) {
            throw new IllegalArgumentException("1부터 45까지의 로또만 생성이 가능하다.");
        }
        return number;
    }

    public static LottoNumber valueOf(String value) {
        return valueOf(parse(value));
    }

    private static int parse(String value) {
        String trimmed = value.trim();
        if (trimmed.isEmpty() || !trimmed.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("숫자만 입력이 가능합니다.");
        }
        return Integer.parseInt(trimmed);
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        LottoNumber that = (LottoNumber) o;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    public int getValue() {
        return value;
    }
}