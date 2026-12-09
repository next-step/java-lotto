package lotto.manual;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import lotto.manual.domain.AutoLottosGenerator;
import lotto.manual.domain.CompositeLottosGenerator;
import lotto.manual.domain.Lotto;
import lotto.manual.domain.LottoNumber;
import lotto.manual.domain.LottoNumbers;
import lotto.manual.domain.LottoStatistics;
import lotto.manual.domain.Lottos;
import lotto.manual.domain.LottosGenerator;
import lotto.manual.domain.ManualLottosGenerator;
import lotto.manual.domain.Money;
import lotto.manual.domain.WinningNumbers;
import lotto.manual.view.InputView;
import lotto.manual.view.ResultView;

public class LottoApplication {

    private LottoApplication() {
    }

    public static void main(String[] args) {
        InputView inputView = new InputView();
        int paymentAmount = readWithRetry(inputView::readPurchaseAmount);
        Money money = new Money(paymentAmount);
        int manualCount = readWithRetry(() -> {
            int count = inputView.readManualCount();
            money.validateManualLottoCount(count);
            return count;
        });
        List<Lotto> manualLottos = readManualLottos(inputView, manualCount);
        LottosGenerator generator = new CompositeLottosGenerator(List.of(
            new ManualLottosGenerator(manualLottos),
            new AutoLottosGenerator()
        ));
        Lottos purchasedLottos = generator.generate(money);
        ResultView.printPurchasedLottos(purchasedLottos, manualCount);

        LottoNumbers drawnNumbers = readWithRetry(() -> new LottoNumbers(inputView.readWinningNumbers()));
        WinningNumbers winningNumbers = readWithRetry(() -> {
            LottoNumber bonusNumber = LottoNumber.of(inputView.readBonusNumber());
            return new WinningNumbers(drawnNumbers, bonusNumber);
        });
        LottoStatistics statistics = purchasedLottos.statistics(winningNumbers);
        ResultView.printWinningStatistics(statistics);
    }

    private static List<Lotto> readManualLottos(InputView inputView, int manualCount) {
        if (manualCount == 0) {
            return List.of();
        }

        inputView.printManualNumbersPrompt();
        List<Lotto> manualLottos = new ArrayList<>();
        for (int i = 0; i < manualCount; i++) {
            manualLottos.add(readWithRetry(() -> new Lotto(new LottoNumbers(inputView.readLottoNumbers()))));
        }
        return manualLottos;
    }

    private static <T> T readWithRetry(Supplier<T> input) {
        while (true) {
            try {
                return input.get();
            } catch (NumberFormatException exception) {
                ResultView.printInputError("정수를 입력해 주세요.");
            } catch (IllegalArgumentException exception) {
                ResultView.printInputError(exception.getMessage());
            }
        }
    }
}
