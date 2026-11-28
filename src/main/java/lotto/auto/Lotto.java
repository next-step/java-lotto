package lotto.auto;

import java.util.HashSet;
import java.util.List;

public class Lotto {
    public static final int PRICE = 1_000;

    private final List<Integer> numbers;

    public static int calculateQuantity(int amount) {
        return amount / PRICE;
    }

    public Lotto(LottoNumberGenerator lottoNumberGenerator) {
        this(lottoNumberGenerator.generate());
    }

    public Lotto(List<Integer> numbers) {
        if (numbers.stream().anyMatch(number -> number < 1 || number > 45)) {
            throw new IllegalArgumentException("로또 번호는 1 이상 45 이하의 숫자만 입력 가능합니다.");
        }

        if (numbers.size() != 6) {
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
        }

        if (new HashSet<>(numbers).size() < numbers.size()) {
            throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
        }

        this.numbers = numbers;
    }

    public boolean hasExactMatchCount(Lotto lotto, int matchCount) {
        return (int) numbers.stream()
            .filter(lotto.numbers::contains)
            .count() == matchCount;
    }

    @Override
    public String toString() {
        return numbers.stream()
            .sorted()
            .toList()
            .toString();
    }
}
