package lotto.application;

import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoResult;
import lotto.domain.Money;
import lotto.view.InputView;
import lotto.view.ResultView;

public class LottoGame {

    public void run() {
        Money money = new Money(InputView.readPurchaseAmount());
        LottoMachine machine = new LottoMachine(money);
        ResultView.printLottos(machine.getLottos());

        Lotto winningLotto = InputView.readWinningLotto();
        LottoResult result = machine.resultOf(winningLotto);

        ResultView.printStatistics(result);
    }
}
