package lotto.view;

import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.Rank;

import java.util.Arrays;

public class ResultView {

    private static final double BREAK_EVEN_RATE = 1;

    public static void viewLottos(PurchaseAmount purchaseAmount, Lottos lottos) {
        System.out.println();
        System.out.println("수동으로 " + purchaseAmount.manualCount() + "장, 자동으로 " + purchaseAmount.autoCount() + "개를 구매했습니다.");
        lottos.getLottos().forEach(lotto -> System.out.println(lotto.getNumbers()));
    }

    public static void viewError(String message) {
        System.out.println("[ERROR] " + message);
    }

    public static void viewResult(LottoResult result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---------");
        Arrays.stream(Rank.values())
                .filter(rank -> rank != Rank.MISS)
                .forEach(rank -> viewRank(rank, result.countOf(rank)));
        viewProfitRate(result.profitRate());
    }

    private static void viewRank(Rank rank, int count) {
        if (rank == Rank.SECOND) {
            System.out.println(rank.getMatchCount() + "개 일치, 보너스 볼 일치(" + rank.getMoney() + "원) - " + count + "개");
            return;
        }
        System.out.println(rank.getMatchCount() + "개 일치 (" + rank.getMoney() + "원)- " + count + "개");
    }

    private static void viewProfitRate(double profitRate) {
        System.out.print("총 수익률은 " + profitRate + "입니다.");
        if (profitRate < BREAK_EVEN_RATE) {
            System.out.print("(기준이 1이기 때문에 결과적으로 손해라는 의미임)");
        }
        System.out.println();
    }
}
