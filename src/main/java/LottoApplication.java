import domain.*;
import view.InputView;
import view.ResultView;

import java.util.List;

public class LottoApplication {

    public static void main(String[] args) {

        PurchaseAmount purchaseAmount = new PurchaseAmount(InputView.inputAmount());
        int manualCount = InputView.inputManualCount();
        List<String> manualNumbers = InputView.inputManualNumbers(manualCount);

        Lottos lottos = purchase(purchaseAmount, manualNumbers);

        Lotto winningNumbers = new Lotto(InputView.inputWinningNumbers());
        LottoNumber bonusNumber = new LottoNumber(InputView.inputBonusNumber());
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        printResult(lottos, winningLotto, purchaseAmount);
    }

    private static Lottos purchase(PurchaseAmount purchaseAmount, List<String> manualNumbers) {
        Lottos manual = Lottos.manual(manualNumbers);
        Lottos auto = Lottos.auto(purchaseAmount.ticketCount() - manual.size());
        Lottos lottos = manual.merge(auto);

        ResultView.printPurchaseCount(manual.size(), auto.size());
        ResultView.printLottos(lottos.getLottoList());
        return lottos;
    }

    private static void printResult(Lottos lottos, WinningLotto winningLotto, PurchaseAmount purchaseAmount) {
        WinningStatistics winningStatistics = new WinningStatistics(lottos.checkResult(winningLotto));

        ResultView.printStatistics(winningStatistics);
        ResultView.printProfitRate(winningStatistics.profitRate(purchaseAmount));
    }
}
