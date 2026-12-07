package lotto;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.LottoPurchase;
import lotto.domain.Lottos;
import lotto.domain.ManualLottoCount;
import lotto.domain.PurchaseAmount;
import lotto.domain.RandomLottoGenerator;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoApplication {

    public static void main(String[] args) {
        PurchaseAmount purchaseAmount = InputView.readPurchaseAmount(PurchaseAmount::new);
        LottoPurchase lottoPurchase = InputView.readManualLottoCount(
                count -> new LottoPurchase(purchaseAmount, new ManualLottoCount(count)));
        List<Lotto> manualLottos = InputView.readManualLottos(lottoPurchase.getManualLottoCount(), Lotto::new);
        Lottos lottos = new Lottos(lottoPurchase, manualLottos, new RandomLottoGenerator());
        OutputView.printLottos(lottos.getLottos(), manualLottos.size());

        Lotto winningNumbers = InputView.readWinningNumbers(Lotto::new);
        WinningLotto winningLotto = InputView.readBonusBall(
                bonusBall -> new WinningLotto(winningNumbers, LottoNumber.of(bonusBall)));
        OutputView.printResult(lottos.getResult(winningLotto), purchaseAmount);
    }
}
