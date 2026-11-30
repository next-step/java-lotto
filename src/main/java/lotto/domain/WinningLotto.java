package lotto.domain;

public class WinningLotto {
    private final Lotto lotto;
    private final LottoNumber bonusBallNumber;

    public WinningLotto(Lotto lotto, LottoNumber bonusBallNumber) {
        this.lotto = lotto;
        this.bonusBallNumber = bonusBallNumber;
    }

    public Prize matchPrize(Lotto other) {
        return Prize.of(lotto.matchCount(other), other.contains(bonusBallNumber));
    }
}
