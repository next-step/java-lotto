package lotto.manual.domain;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public final class LottoNumbers {

    public static final int SIZE = 6;

    private final List<LottoNumber> numbers;

    public LottoNumbers(int... numbers) {
        this(Arrays.stream(numbers).mapToObj(LottoNumber::of).toList());
    }

    public LottoNumbers(List<LottoNumber> numbers) {
        this.numbers = List.copyOf(numbers);
        if (this.numbers.size() != SIZE) {
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
        }
        if (new HashSet<>(this.numbers).size() != SIZE) {
            throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
        }
    }

    public boolean contains(LottoNumber number) {
        return numbers.contains(number);
    }

    public int countMatchingNumbers(LottoNumbers other) {
        return (int) numbers.stream()
            .filter(other::contains)
            .count();
    }

    @Override
    public String toString() {
        return numbers.stream()
            .map(LottoNumber::value)
            .sorted()
            .toList()
            .toString();
    }
}
