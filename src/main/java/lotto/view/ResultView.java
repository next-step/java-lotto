package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Prize;

import java.util.List;

public class ResultView {

    private static final double BREAK_EVEN = 1;
    private static final String LOSS_NOTICE = "(기준이 1이기 때문에 결과적으로 손해라는 의미임)";
    private static final List<Prize> PRIZES_IN_ORDER =
            List.of(Prize.FOURTH, Prize.THIRD, Prize.SECOND, Prize.SECOND_WITH_BONUS, Prize.FIRST);

    private ResultView() {
    }

    public static void printLottos(int manualCount, List<Lotto> lottos) {
        System.out.println(toPurchaseMessage(lottos.size() - manualCount, manualCount));
        for (Lotto lotto : lottos) {
            System.out.println(toLottoLine(lotto));
        }
        System.out.println();
    }

    public static void printStatistics(LottoResult result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---------");
        for (Prize prize : PRIZES_IN_ORDER) {
            System.out.println(toPrizeLine(prize, result.countOf(prize)));
        }
        System.out.println(toProfitRateMessage(result.profitRate()));
    }

    static String toPurchaseMessage(int autoCount, int manualCount) {
        if (manualCount > 0) {
            return "수동으로 " + manualCount + "장, 자동으로 " + autoCount + "개를 구매했습니다.";
        }
        return autoCount + "개를 구매했습니다.";
    }

    static String toLottoLine(Lotto lotto) {
        return lotto.getNumbers().toString();
    }

    static String toPrizeLine(Prize prize, int count) {
        if (prize == Prize.SECOND_WITH_BONUS) {
            return prize.getCount() + "개 일치, 보너스 볼 일치(" + prize.getMoney() + "원) - " + count + "개";
        }
        return prize.getCount() + "개 일치 (" + prize.getMoney() + "원)- " + count + "개";
    }

    static String toProfitRateMessage(double rate) {
        String message = "총 수익률은 " + rate + "입니다.";
        if (rate < BREAK_EVEN) {
            return message + LOSS_NOTICE;
        }
        return message;
    }
}
