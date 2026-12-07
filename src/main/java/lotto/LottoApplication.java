package lotto;

import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;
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
        PurchaseAmount purchaseAmount = retry(() -> new PurchaseAmount(InputView.readPurchaseAmount()));
        LottoPurchase lottoPurchase = retry(() ->
                new LottoPurchase(purchaseAmount, new ManualLottoCount(InputView.readManualLottoCount())));
        List<Lotto> manualLottos = readManualLottos(lottoPurchase.getManualLottoCount());
        Lottos lottos = new Lottos(lottoPurchase, manualLottos, new RandomLottoGenerator());
        OutputView.printLottos(lottos.getLottos(), manualLottos.size());

        WinningLotto winningLotto = readWinningLotto();
        OutputView.printResult(lottos.getResult(winningLotto), purchaseAmount);
    }

    private static List<Lotto> readManualLottos(int manualLottoCount) {
        InputView.printManualLottoNumbersGuide();
        return Stream.generate(() -> retry(() -> new Lotto(InputView.readLottoNumbers())))
                .limit(manualLottoCount)
                .toList();
    }

    private static WinningLotto readWinningLotto() {
        Lotto winningNumbers = retry(() -> new Lotto(InputView.readWinningNumbers()));
        return retry(() -> new WinningLotto(winningNumbers, LottoNumber.of(InputView.readBonusBall())));
    }

    private static <T> T retry(Supplier<T> reader) {
        try {
            return reader.get();
        } catch (IllegalArgumentException exception) {
            OutputView.printError(exception.getMessage());
            return retry(reader);
        }
    }
}
