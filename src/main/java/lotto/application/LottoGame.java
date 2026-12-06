package lotto.application;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.ResultView;

public class LottoGame {

    public void run() {
        Money money = new Money(InputView.readPurchaseAmount());
        PurchaseCount purchaseCount = new PurchaseCount(money);
        int manualLottoCount = InputView.readManualLottoCount(purchaseCount);
        Lottos manualLottos = InputView.readManualLottos(manualLottoCount);
        LottoMachine machine = new LottoMachine(purchaseCount, manualLottos);
        ResultView.printLottos(manualLottoCount, machine.getLottos());
        WinningLotto winningLotto = new WinningLotto(InputView.readWinningLotto(), InputView.readBonusBallNumber());
        LottoResult result = machine.resultOf(winningLotto);

        ResultView.printStatistics(result);
    }
}
