import domain.*;
import view.InputView;
import view.ResultView;

public class LottoApplication {

    public static void main(String[] args) {

        PurchaseAmount purchaseAmount = inputPurchaseAmount();
        LottoCount totalCount = purchaseAmount.ticketCount();
        LottoCount manualCount = inputManualCount(totalCount);
        Lottos manual = inputManualLottos(manualCount.value());

        Lottos lottos = purchase(totalCount.minus(manualCount), manual);

        Lotto winningNumbers = inputWinningNumbers();
        WinningLotto winningLotto = inputWinningLotto(winningNumbers);

        printResult(lottos, winningLotto, purchaseAmount);
    }

    private static PurchaseAmount inputPurchaseAmount() {
        while (true) {
            try {
                return new PurchaseAmount(InputView.inputAmount());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static LottoCount inputManualCount(LottoCount totalCount) {
        while (true) {
            try {
                LottoCount manualCount = new LottoCount(InputView.inputManualCount());
                totalCount.minus(manualCount);
                return manualCount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static Lottos inputManualLottos(int manualCount) {
        while (true) {
            try {
                return Lottos.manual(InputView.inputManualNumbers(manualCount));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static Lotto inputWinningNumbers() {
        while (true) {
            try {
                return new Lotto(InputView.inputWinningNumbers());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static WinningLotto inputWinningLotto(Lotto winningNumbers) {
        while (true) {
            try {
                return new WinningLotto(winningNumbers, LottoNumber.valueOf(InputView.inputBonusNumber()));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static Lottos purchase(LottoCount autoCount, Lottos manual) {
        Lottos auto = Lottos.auto(autoCount);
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