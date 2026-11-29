package lotto.application;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.ResultView;

public class LottoGame {

    public void run() {
        Money money = new Money(InputView.readPurchaseAmount());
        LottoMachine machine = new LottoMachine(money);
        ResultView.printLottos(machine.getLottos());

        Lotto winningLotto = InputView.readWinningLotto();
        LottoNumber bonusBallNumber = InputView.readBonusBallNumber();
        LottoResult result = machine.resultOf(winningLotto, bonusBallNumber);

        ResultView.printStatistics(result);
    }
}
