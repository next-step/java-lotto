package lotto.manual.domain;

import java.util.List;

public class WinningLotto {

    private final Lotto winningLotto;
    private final LottoNumber bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        this(new Lotto(winningNumbers.stream().map(LottoNumber::new).toList()), new LottoNumber(bonusNumber));
    }

    public WinningLotto(Lotto winningLotto, LottoNumber bonusNumber) {
        if (winningLotto.isContain(bonusNumber)) {
            throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }

        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    public Lotto getLotto() {
        return winningLotto;
    }

    public LottoNumber getBonusNumber() {
        return bonusNumber;
    }
}
