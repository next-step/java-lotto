package lotto;

import lotto.domain.Lotto;
import lotto.domain.LottoCount;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningLotto;
import lotto.domain.generator.AutoLottosGenerator;
import lotto.domain.generator.CompositeLottosGenerator;
import lotto.domain.generator.LottosGenerator;
import lotto.domain.generator.ManualLottosGenerator;
import lotto.view.InputView;
import lotto.view.ResultView;

import java.util.List;

public class LottoApplication {

    public static void main(String[] args) {
        PurchaseAmount purchaseAmount = readPurchaseAmount();
        LottoCount lottoCount = readLottoCount(purchaseAmount);
        Lottos lottos = readLottos(purchaseAmount, lottoCount);
        ResultView.viewLottos(lottoCount, lottos);

        Lotto winningNumbers = readWinningNumbers();
        WinningLotto winningLotto = readWinningLotto(winningNumbers);
        ResultView.viewResult(lottos.match(winningLotto));
    }

    private static PurchaseAmount readPurchaseAmount() {
        try {
            return new PurchaseAmount(InputView.readPurchaseAmount());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readPurchaseAmount();
        }
    }

    private static LottoCount readLottoCount(PurchaseAmount purchaseAmount) {
        try {
            return new LottoCount(purchaseAmount, InputView.readManualCount());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readLottoCount(purchaseAmount);
        }
    }

    private static Lottos readLottos(PurchaseAmount purchaseAmount, LottoCount lottoCount) {
        try {
            LottosGenerator generator = new CompositeLottosGenerator(
                    new ManualLottosGenerator(readManualLottos(lottoCount)),
                    new AutoLottosGenerator());
            return new Lottos(generator.generate(purchaseAmount.getAmount()));
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readLottos(purchaseAmount, lottoCount);
        }
    }

    private static List<Lotto> readManualLottos(LottoCount lottoCount) {
        return InputView.readManualNumbers(lottoCount.manualCount()).stream()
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
