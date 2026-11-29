package lotto.auto.view;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import lotto.auto.domain.Lotto;
import lotto.auto.domain.LottoRank;
import lotto.auto.domain.LottoStatistics;
import lotto.auto.domain.LottoTicket;

public final class ResultView {

    private ResultView() {
    }

    public static void printLottoTicket(LottoTicket lottoTicket) {
        List<Lotto> lottos = lottoTicket.getLottos();
        System.out.printf("%d개를 구매했습니다.%n", lottos.size());
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public static void printWinningStatistics(LottoStatistics statistics) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---------");

        for (LottoRank rank : LottoRank.values()) {
            if (rank == LottoRank.NONE) {
                continue;
            }
            int count = statistics.getStatistics().getOrDefault(rank, 0);
            System.out.printf("%d개 일치 (%d원)- %d개%n", rank.getMatchCount(), rank.getWinningPrice(), count);
        }

        double returnRate = statistics.returnRate();
        String displayedRate = BigDecimal.valueOf(returnRate).setScale(2, RoundingMode.DOWN).toPlainString();
        String note = returnRate < 1 ? "(기준이 1이기 때문에 결과적으로 손해라는 의미임)" : "";
        System.out.printf("총 수익률은 %s입니다.%s%n", displayedRate, note);
    }
}
