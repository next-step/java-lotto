package lotto.application;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.ResultView;

import java.util.List;

public class LottoGame {

    public void run() {
        Purchase purchase = InputView.readPurchase();
        int manualLottoCount = InputView.readManualLottoCount(purchase);
        Lottos manualLottos = InputView.readManualLottos(manualLottoCount);

        LottoMachine machine = new LottoMachine(purchase.money(), generator(manualLottos));
        ResultView.printLottos(manualLottoCount, machine.getLottos());

        LottoResult result = machine.resultOf(InputView.readWinningLotto());
        ResultView.printStatistics(result);
    }

    private static LottosGenerator generator(Lottos manualLottos) {
        return new LottosGenerators(List.of(
                new ManualLottosGenerator(manualLottos),
                new AutoLottosGenerator()));
    }
}
