import domain.*;
import view.InputView;
import view.ResultView;

public class LottoApplication {

    public static void main(String[] args) {

        Money money = inputMoney();
        LottoCount totalCount = money.ticketCount();
        LottoCount manualCount = inputManualCount(totalCount);
        ManualLottosGenerator manualGenerator = inputManualGenerator(manualCount.value());


        LottosGenerator generator = CompositeLottosGenerator.manualFirst(manualGenerator, new AutoLottosGenerator());
        Lottos lottos = purchase(money, generator);
        printPurchase(lottos, manualCount);

        Lotto winningNumbers = inputWinningNumbers();
        WinningLotto winningLotto = inputWinningLotto(winningNumbers);

        printResult(lottos, winningLotto, money);
    }

    private static Money inputMoney() {
        while (true) {
            try {
                return Money.forPurchase(InputView.inputAmount());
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

    private static ManualLottosGenerator inputManualGenerator(int manualCount) {
        while (true) {
            try {
                return new ManualLottosGenerator(InputView.inputManualNumbers(manualCount));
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


    private static Lottos purchase(Money money, LottosGenerator generator) {
        return generator.generate(money);
    }



    private static void printPurchase(Lottos lottos, LottoCount manualCount) {
        LottoCount autoCount = new LottoCount(lottos.size()).minus(manualCount);

        ResultView.printPurchaseCount(manualCount.value(), autoCount.value());
        ResultView.printLottos(lottos.getLottoList());
    }


    private static void printResult(Lottos lottos, WinningLotto winningLotto, Money money) {
        WinningStatistics winningStatistics = new WinningStatistics(lottos.checkResult(winningLotto));

        ResultView.printStatistics(winningStatistics);
        ResultView.printProfitRate(winningStatistics.profitRate(money));
    }
}