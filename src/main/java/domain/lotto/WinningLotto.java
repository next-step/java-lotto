package domain.lotto;

public class WinningLotto {

	private final Lotto lotto;
	private final LottoNumber bonusNumber;

	public WinningLotto(Lotto lotto, int bonusNumber) {
		this(lotto, LottoNumber.of(bonusNumber));
	}

	public WinningLotto(Lotto lotto, LottoNumber bonusNumber) {
		if (lotto.contains(bonusNumber)) {
			throw new IllegalArgumentException("보너스 볼은 당첨 번호와 중복될 수 없습니다.");
		}
		this.lotto = lotto;
		this.bonusNumber = bonusNumber;
	}

	public Rank rank(Lotto other) {
		return Rank.valueOf(lotto.countMatch(other), other.contains(bonusNumber));
	}
}
