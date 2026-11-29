package lotto.auto;

import java.util.Scanner;
import lotto.auto.domain.Lotto;
import lotto.auto.domain.LottoService;
import lotto.auto.domain.LottoStatistics;
import lotto.auto.domain.LottoTicket;
import lotto.auto.view.InputView;
import lotto.auto.view.ResultView;

public class LottoApplication {

    public static void main(String[] args) {
        LottoService lottoService = new LottoService();

        try (Scanner scanner = new Scanner(System.in)) {
            int purchaseAmount = InputView.readPurchaseAmount(scanner);
            LottoTicket lottoTicket = lottoService.generateLottoTicket(purchaseAmount);
            ResultView.printLottoTicket(lottoTicket);

            int[] winningNumbers = InputView.readWinningNumbers(scanner);
            lottoService.setWinningLotto(new Lotto(winningNumbers));

            LottoStatistics statistics = lottoService.calculateWinningStatistics(lottoTicket);
            ResultView.printWinningStatistics(statistics);
        }
    }
}
