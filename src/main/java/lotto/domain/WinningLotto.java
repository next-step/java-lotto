package lotto.domain;

public class WinningLotto {

    private final Lotto winningNumbers;
    private final LottoNumber bonusBall;

    public WinningLotto(Lotto winningNumbers, LottoNumber bonusBall) {
        validateBonusBall(winningNumbers, bonusBall);
        this.winningNumbers = winningNumbers;
        this.bonusBall = bonusBall;
    }

    private void validateBonusBall(Lotto winningNumbers, LottoNumber bonusBall) {
        if (winningNumbers.contains(bonusBall)) {
            throw new IllegalArgumentException("Bonus ball must not be one of the winning numbers: " + bonusBall.value());
        }
    }
}
