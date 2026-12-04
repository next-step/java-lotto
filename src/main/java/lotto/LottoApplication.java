package lotto;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.RandomLottoGenerator;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoApplication {

    public static void main(String[] args) {
        PurchaseAmount purchaseAmount = new PurchaseAmount(InputView.readPurchaseAmount());
        int manualLottoCount = InputView.readManualLottoCount();
        List<Lotto> manualLottos = InputView.readManualLottoNumbers(manualLottoCount).stream()
                .map(Lotto::new)
                .toList();
        Lottos lottos = new Lottos(purchaseAmount, manualLottos, new RandomLottoGenerator());
        OutputView.printLottos(lottos.getLottos(), manualLottos.size());

        Lotto winningNumbers = new Lotto(InputView.readWinningNumbers());
        LottoNumber bonusBall = LottoNumber.of(InputView.readBonusBall());
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusBall);
        LottoResult result = lottos.getResult(winningLotto);
        OutputView.printResult(result, purchaseAmount);
    }
}
