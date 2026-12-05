package lotto.manual.domain;

import java.util.List;

public class LottoDrawResult {

    private final Lotto winningLotto;
    private final LottoNumber bonusNumber;

    public LottoDrawResult(List<Integer> winningLotto, int bonusNumber) {
        this(new Lotto(winningLotto.stream().map(LottoNumber::new).toList()), new LottoNumber(bonusNumber));
    }

    public LottoDrawResult(Lotto winningLotto, LottoNumber bonusNumber) {
        if (winningLotto.isContain(bonusNumber)) {
            throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }

        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    public Lotto getWinningLotto() {
        return winningLotto;
    }

    public LottoNumber getBonusNumber() {
        return bonusNumber;
    }
}
