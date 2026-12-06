package lotto.application;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.ResultView;

public class LottoGame {

    public void run() {
        Money money = new Money(InputView.readPurchaseAmount());
        LottoMachine machine = new LottoMachine(new PurchaseCount(money));
        ResultView.printLottos(machine.getLottos());
        WinningLotto winningLotto = new WinningLotto(InputView.readWinningLotto(), InputView.readBonusBallNumber());
        LottoResult result = machine.resultOf(winningLotto);

        ResultView.printStatistics(result);
    }
}
