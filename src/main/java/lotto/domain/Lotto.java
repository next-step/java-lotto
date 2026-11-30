package lotto.domain;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Lotto {

    public static final int NUMBERS_SIZE = 6;
    public static final int PRICE = 1000;

    private final List<LottoNumber> numbers;

    public Lotto(int... numbers) {
        this(Arrays.stream(numbers)
                .mapToObj(LottoNumber::new)
                .toList());
    }

    public Lotto(List<LottoNumber> numbers) {
        validateNumbersCount(numbers);
        validateNoDuplicates(numbers);
        this.numbers = List.copyOf(numbers);
    }

    private static void validateNumbersCount(List<LottoNumber> numbers) {
        if (numbers.size() != NUMBERS_SIZE) {
            throw new RuntimeException("로또 번호 개수가 올바르지 않습니다.");
        }
    }

    private static void validateNoDuplicates(List<LottoNumber> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new RuntimeException("중복된 수를 가질 수 없습니다.");
        }
    }

    public int matchCount(Lotto other) {
        return (int) numbers.stream()
                .filter(other.numbers::contains)
                .count();
    }

    public Rank rank(Lotto other) {
        //TODO Rank 위치 리팩토링
        return Rank.from(matchCount(other), false);
    }

    public boolean contains(LottoNumber number) {
        return numbers.contains(number);
    }

    public List<LottoNumber> getNumbers() {
        return numbers;
    }
}
