package lotto.domain;

public class WinningLotto {
    private final Lotto lotto;
    private final LottoNumber bonusBallNumber;

    public WinningLotto(Lotto lotto, LottoNumber bonusBallNumber) {
        if (isDuplicated(lotto, bonusBallNumber)) {
            throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다: " + bonusBallNumber);
        }
        this.lotto = lotto;
        this.bonusBallNumber = bonusBallNumber;
    }

    public Prize matchPrize(Lotto other) {
        return Prize.of(lotto.matchCount(other), other.contains(bonusBallNumber));
    }

    private static boolean isDuplicated(Lotto lotto, LottoNumber bonusBallNumber) {
        return lotto.contains(bonusBallNumber);
    }
}
