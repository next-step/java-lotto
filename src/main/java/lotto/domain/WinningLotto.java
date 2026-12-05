package lotto.domain;

public class WinningLotto {

    private final Lotto winningNumbers;
    private final LottoNumber bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        this(winningNumbers, LottoNumber.valueOf(bonusNumber));
    }

    public WinningLotto(Lotto winningNumbers, LottoNumber bonusNumber) {
        validateBonusNotDuplicated(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private static void validateBonusNotDuplicated(Lotto winningNumbers, LottoNumber bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new RuntimeException("보너스 볼은 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public Rank rank(Lotto lotto) {
        return Rank.from(winningNumbers.matchCount(lotto), lotto.contains(bonusNumber));
    }
}
