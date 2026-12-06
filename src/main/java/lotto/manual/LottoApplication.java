package lotto.manual;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import lotto.manual.domain.Lotto;
import lotto.manual.domain.LottoBudget;
import lotto.manual.domain.LottoNumber;
import lotto.manual.domain.LottoPurchase;
import lotto.manual.domain.LottoStatistics;
import lotto.manual.domain.LottoTicket;
import lotto.manual.domain.WinningLotto;
import lotto.manual.view.InputView;
import lotto.manual.view.ResultView;

public class LottoApplication {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        int paymentAmount = readWithRetry(inputView::readPurchaseAmount);
        LottoBudget budget = new LottoBudget(paymentAmount);
        LottoPurchase purchase = new LottoPurchase(budget);

        int manualCount = readWithRetry(() -> {
            int count = inputView.readManualCount();
            purchase.validateManualCount(count);
            return count;
        });
        List<Lotto> manualLottos = readManualLottos(inputView, manualCount);
        LottoTicket lottoTicket = purchase.ticket(manualLottos);
        ResultView.printLottoTicket(lottoTicket, manualCount);

        Lotto winningNumbers = readWithRetry(() -> new Lotto(inputView.readWinningNumbers()));
        WinningLotto winningLotto = readWithRetry(() -> {
            LottoNumber bonusNumber = new LottoNumber(inputView.readBonusNumber());
            return new WinningLotto(winningNumbers, bonusNumber);
        });
        LottoStatistics statistics = lottoTicket.statistics(winningLotto);
        ResultView.printWinningStatistics(statistics);
    }

    private static List<Lotto> readManualLottos(InputView inputView, int manualCount) {
        if (manualCount == 0) {
            return List.of();
        }

        inputView.printManualNumbersPrompt();
        List<Lotto> manualLottos = new ArrayList<>();
        for (int i = 0; i < manualCount; i++) {
            manualLottos.add(readWithRetry(() -> new Lotto(inputView.readLottoNumbers())));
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
