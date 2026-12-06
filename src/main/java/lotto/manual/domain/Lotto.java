package lotto.manual.domain;

import java.util.Objects;

public class Lotto {

    private final LottoNumbers numbers;
    private final LottoPrice price;

    public Lotto(LottoNumbers numbers) {
        this(numbers, LottoPrice.DEFAULT);
    }

    public Lotto(LottoNumbers numbers, LottoPrice price) {
        this.numbers = Objects.requireNonNull(numbers);
        this.price = Objects.requireNonNull(price);
    }

    public int price() {
        return price.value();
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
