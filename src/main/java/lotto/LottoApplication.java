package lotto;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.ResultView;

import java.util.List;

public class LottoApplication {

    public static void main(String[] args) {
        PurchaseAmount purchaseAmount = new PurchaseAmount(InputView.readPurchaseAmount(), InputView.readManualCount());
        List<Lotto> manualLottos = InputView.readManualNumbers(purchaseAmount.manualCount()).stream()
                .map(Lotto::new)
                .toList();
        Lottos lottos = new Lottos(manualLottos, purchaseAmount);
        ResultView.viewLottos(purchaseAmount, lottos);

        Lotto winningNumbers = new Lotto(InputView.readWinningNumbers());
        WinningLotto winningLotto = new WinningLotto(winningNumbers, InputView.readBonusNumber());
        ResultView.viewResult(lottos.match(winningLotto));
    }
}
