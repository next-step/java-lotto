package lotto;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.ResultView;

public class LottoApplication {

    public static void main(String[] args) {
        Lottos lottos = new Lottos(InputView.readPurchaseAmount());
        ResultView.viewLottos(lottos);

        Lotto winningNumbers = new Lotto(InputView.readWinningNumbers());
        WinningLotto winningLotto = new WinningLotto(winningNumbers, InputView.readBonusNumber());
        ResultView.viewResult(lottos.match(winningLotto));
    }
}
