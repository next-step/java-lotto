package lotto.manual.domain;

import java.util.Objects;

public class Lotto {

    public static final int PRICE = 1_000;

    private final LottoNumbers numbers;

    public Lotto(LottoNumbers numbers) {
        this.numbers = Objects.requireNonNull(numbers);
    }

    public LottoRank rank(WinningNumbers winningNumbers) {
        return LottoRank.valueOf(
            numbers.countMatchingNumbers(winningNumbers.numbers()),
            numbers.contains(winningNumbers.bonusNumber())
        );
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
