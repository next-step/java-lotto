package lotto.application;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.ResultView;

public class LottoGame {

    public void run() {
        PurchaseCount purchaseCount = InputView.readPurchaseCount();
        int manualLottoCount = InputView.readManualLottoCount(purchaseCount);
        Lottos manualLottos = InputView.readManualLottos(manualLottoCount);

        LottoMachine machine = new LottoMachine(purchaseCount, manualLottos);
        ResultView.printLottos(manualLottoCount, machine.getLottos());

        LottoResult result = machine.resultOf(InputView.readWinningLotto());
        ResultView.printStatistics(result);
    }
}
