package lotto.auto;

import java.util.List;
import java.util.Scanner;
import lotto.auto.domain.LottoDrawResult;
import lotto.auto.domain.LottoStatistics;
import lotto.auto.domain.LottoTicket;
import lotto.auto.view.InputView;
import lotto.auto.view.ResultView;

public class LottoApplication {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int purchaseAmount = InputView.readPurchaseAmount(scanner);
            LottoTicket lottoTicket = new LottoTicket(purchaseAmount);
            ResultView.printLottoTicket(lottoTicket);

            List<Integer> winningNumbers = InputView.readWinningNumbers(scanner);
            int bonusNumber = InputView.readBonusNumber(scanner);
            LottoDrawResult drawResult = new LottoDrawResult(winningNumbers, bonusNumber);
            LottoStatistics statistics = lottoTicket.match(drawResult);
            ResultView.printWinningStatistics(statistics);
        }
    }
}
