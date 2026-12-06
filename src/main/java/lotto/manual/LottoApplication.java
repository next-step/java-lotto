package lotto.manual;

import java.util.List;
import java.util.Scanner;
import lotto.manual.domain.Lotto;
import lotto.manual.domain.LottoBudget;
import lotto.manual.domain.LottoNumberGenerator;
import lotto.manual.domain.LottoPurchase;
import lotto.manual.domain.LottoStatistics;
import lotto.manual.domain.LottoTicket;
import lotto.manual.domain.WinningLotto;
import lotto.manual.view.InputView;
import lotto.manual.view.ResultView;

public class LottoApplication {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            LottoBudget budget = new LottoBudget(InputView.readPurchaseAmount(scanner));
            LottoPurchase purchase = new LottoPurchase(budget, new LottoNumberGenerator());

            int manualCount = InputView.readManualCount(scanner);
            purchase.validateManualCount(manualCount);
            List<Lotto> manualLottos = InputView.readManualLottos(scanner, manualCount);
            LottoTicket lottoTicket = purchase.ticket(manualLottos);
            ResultView.printLottoTicket(lottoTicket, manualCount);

            List<Integer> winningNumbers = InputView.readWinningNumbers(scanner);
            int bonusNumber = InputView.readBonusNumber(scanner);
            WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);
            LottoStatistics statistics = lottoTicket.statistics(winningLotto);
            ResultView.printWinningStatistics(statistics);
        }
    }
}
