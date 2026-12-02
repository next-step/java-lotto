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
        PurchaseAmount purchaseAmount = readPurchaseAmount();
        Lottos lottos = readLottos(purchaseAmount);
        ResultView.viewLottos(purchaseAmount, lottos);

        Lotto winningNumbers = readWinningNumbers();
        WinningLotto winningLotto = readWinningLotto(winningNumbers);
        ResultView.viewResult(lottos.match(winningLotto));
    }

    private static PurchaseAmount readPurchaseAmount() {
        try {
            return new PurchaseAmount(InputView.readPurchaseAmount(), InputView.readManualCount());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readPurchaseAmount();
        }
    }

    private static Lottos readLottos(PurchaseAmount purchaseAmount) {
        try {
            return new Lottos(readManualLottos(purchaseAmount), purchaseAmount);
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readLottos(purchaseAmount);
        }
    }

    private static List<Lotto> readManualLottos(PurchaseAmount purchaseAmount) {
        return InputView.readManualNumbers(purchaseAmount.manualCount()).stream()
                .map(Lotto::new)
                .toList();
    }

    private static Lotto readWinningNumbers() {
        try {
            return new Lotto(InputView.readWinningNumbers());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readWinningNumbers();
        }
    }

    private static WinningLotto readWinningLotto(Lotto winningNumbers) {
        try {
            return new WinningLotto(winningNumbers, InputView.readBonusNumber());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readWinningLotto(winningNumbers);
        }
    }
}
