package lotto.manual;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import lotto.manual.domain.Lotto;
import lotto.manual.domain.LottoBudget;
import lotto.manual.domain.LottoNumber;
import lotto.manual.domain.LottoNumbers;
import lotto.manual.domain.LottoPurchase;
import lotto.manual.domain.LottoStatistics;
import lotto.manual.domain.LottoTicket;
import lotto.manual.domain.Lottos;
import lotto.manual.domain.WinningNumbers;
import lotto.manual.view.InputView;
import lotto.manual.view.ResultView;

public class LottoApplication {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        int paymentAmount = readWithRetry(inputView::readPurchaseAmount);
        LottoBudget budget = new LottoBudget(paymentAmount);
        int manualCount = readWithRetry(() -> {
            int count = inputView.readManualCount();
            budget.validateManualCount(count);
            return count;
        });
        Lottos manualLottos = readManualLottos(inputView, manualCount);
        LottoPurchase purchase = new LottoPurchase(budget);
        LottoTicket lottoTicket = purchase.ticket(manualLottos);
        ResultView.printLottoTicket(lottoTicket);

        LottoNumbers drawnNumbers = readWithRetry(() -> toLottoNumbers(inputView.readWinningNumbers()));
        WinningNumbers winningNumbers = readWithRetry(() -> {
            LottoNumber bonusNumber = LottoNumber.of(inputView.readBonusNumber());
            return new WinningNumbers(drawnNumbers, bonusNumber);
        });
        LottoStatistics statistics = lottoTicket.statistics(winningNumbers);
        ResultView.printWinningStatistics(statistics);
    }

    private static Lottos readManualLottos(InputView inputView, int manualCount) {
        if (manualCount == 0) {
            return new Lottos(List.of());
        }

        inputView.printManualNumbersPrompt();
        List<Lotto> manualLottos = new ArrayList<>();
        for (int i = 0; i < manualCount; i++) {
            manualLottos.add(readWithRetry(() -> new Lotto(toLottoNumbers(inputView.readLottoNumbers()))));
        }
        return new Lottos(manualLottos);
    }

    private static LottoNumbers toLottoNumbers(int[] values) {
        return new LottoNumbers(Arrays.stream(values).mapToObj(LottoNumber::of).toList());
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
