package lotto.domain;

import java.util.List;
import java.util.Set;

public class Lotto {

    public static final int LOTTO_SIZE = 6;

    private final List<LottoNumber> numbers;

    public Lotto(List<Integer> numbers) {
        validateSize(numbers);
        List<LottoNumber> lottoNumbers = numbers.stream()
                .map(LottoNumber::new)
                .sorted()
                .toList();
        validateDuplicate(lottoNumbers);
        this.numbers = lottoNumbers;
    }

    public List<Integer> getNumbers() {
        return numbers.stream()
                .map(LottoNumber::value)
                .toList();
    }

    public int countMatches(Lotto other) {
        return (int) numbers.stream()
                .filter(other.numbers::contains)
                .count();
    }

    private void validateSize(List<Integer> numbers) {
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
