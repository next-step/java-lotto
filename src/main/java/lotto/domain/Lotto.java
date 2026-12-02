package lotto.domain;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class Lotto {

    public static final int LOTTO_SIZE = 6;

    private final List<LottoNumber> numbers;

    public Lotto(int... numbers) {
        this(Arrays.stream(numbers)
                .mapToObj(LottoNumber::new)
                .toList());
    }

    public Lotto(List<LottoNumber> numbers) {
        validateSize(numbers);
        validateDuplicate(numbers);
        this.numbers = numbers.stream()
                .sorted()
                .toList();
    }

    public List<Integer> getNumbers() {
        return numbers.stream()
                .map(LottoNumber::value)
                .toList();
    }

    public Rank match(Lotto winningLotto) {
        return Rank.from(countMatches(winningLotto), false);
    }

    public Rank match(Lotto winningLotto, LottoNumber bonusBall) {
        return Rank.from(countMatches(winningLotto), contains(bonusBall));
    }

    public int countMatches(Lotto other) {
        return (int) numbers.stream()
                .filter(other::contains)
                .count();
    }

    public boolean contains(LottoNumber number) {
        return numbers.contains(number);
    }

    private void validateSize(List<LottoNumber> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("Lotto must have " + LOTTO_SIZE + " numbers.");
        }
    }

    private void validateDuplicate(List<LottoNumber> numbers) {
        if (Set.copyOf(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException("Lotto numbers must not be duplicated.");
        }
    }
}
