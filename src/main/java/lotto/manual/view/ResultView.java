package lotto.manual.view;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import lotto.manual.domain.Lotto;
import lotto.manual.domain.LottoRank;
import lotto.manual.domain.LottoStatistics;
import lotto.manual.domain.LottoTicket;

public final class ResultView {

    private static final List<LottoRank> DISPLAY_RANKS = List.of(
        LottoRank.FIFTH, LottoRank.FOURTH, LottoRank.THIRD, LottoRank.SECOND, LottoRank.FIRST
    );

    private ResultView() {
    }

    public static void printInputError(String message) {
        System.out.println(message + " 다시 입력해 주세요.");
    }

    public static void printLottoTicket(LottoTicket lottoTicket, int manualCount) {
        List<Lotto> lottos = lottoTicket.getLottos();
        int autoCount = lottos.size() - manualCount;
        System.out.println();
        System.out.printf("수동으로 %d장, 자동으로 %d개를 구매했습니다.%n", manualCount, autoCount);
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public static void printWinningStatistics(LottoStatistics statistics) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---------");

        for (LottoRank rank : DISPLAY_RANKS) {
            int count = statistics.getStatistics().getOrDefault(rank, 0);
            String format = rank == LottoRank.SECOND
                ? "%d개 일치, 보너스 볼 일치(%d원) - %d개%n"
                : "%d개 일치 (%d원)- %d개%n";
            System.out.printf(format, rank.getMatchCount(), rank.getWinningPrice(), count);
        }

        double returnRate = statistics.returnRate();
        String displayedRate = BigDecimal.valueOf(returnRate).setScale(2, RoundingMode.HALF_UP).toPlainString();
        String note = returnRate < 1 ? "(기준이 1이기 때문에 결과적으로 손해라는 의미임)" : "";
        System.out.printf("총 수익률은 %s입니다.%s%n", displayedRate, note);
    }
}
