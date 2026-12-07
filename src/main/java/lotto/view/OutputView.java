package lotto.view;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.PurchaseAmount;

public class OutputView {

    private OutputView() {
    }

    public static void printLottos(List<Lotto> lottos, int manualLottoCount) {
        System.out.println();
        System.out.println(OutputFormatter.formatPurchaseCount(manualLottoCount, lottos.size() - manualLottoCount));
        lottos.forEach(lotto -> System.out.println(OutputFormatter.formatLotto(lotto)));
    }

    public static void printError(String message) {
        System.out.println("[ERROR] " + message);
    }

    public static void printResult(LottoResult result, PurchaseAmount purchaseAmount) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---------");
        OutputFormatter.formatStatistics(result).forEach(System.out::println);
        System.out.println(OutputFormatter.formatProfitRate(result.getProfitRate(purchaseAmount)));
    }
}
