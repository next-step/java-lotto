package view;

import java.util.ArrayList;
import java.util.List;

import domain.lotto.Lotto;
import domain.lotto.LottoNumber;
import domain.lotto.LottoResult;
import domain.lotto.Lottos;
import domain.lotto.Money;
import domain.lotto.PurchaseCount;
import domain.lotto.Rank;

public class ResultView {

	public static void printLottos(Lottos lottos, PurchaseCount purchaseCount) {
		System.out.println();
		System.out.println("수동으로 " + purchaseCount.manualCount() + "장, 자동으로 " + purchaseCount.autoCount() + "개를 구매했습니다.");
		for (Lotto lotto : lottos.getLottos()) {
			printLotto(lotto);
		}
	}

	private static void printLotto(Lotto lotto) {
		List<Integer> numbers = new ArrayList<>();
		for (LottoNumber number : lotto.getNumbers()) {
			numbers.add(number.getNumber());
		}
		System.out.println(numbers);
	}

	public static void printResult(LottoResult result, Money money) {
		System.out.println();
		System.out.println("당첨 통계");
		System.out.println("---------");
		for (Rank rank : List.of(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST)) {
			printRank(rank, result.countOf(rank));
		}
		printProfitRate(result.profitRate(money));
	}

	private static void printRank(Rank rank, int count) {
		if (rank == Rank.SECOND) {
			System.out.println(rank.getMatchCount() + "개 일치, 보너스 볼 일치(" + rank.getPrize() + "원) - " + count + "개");
			return;
		}
		System.out.println(rank.getMatchCount() + "개 일치 (" + rank.getPrize() + "원)- " + count + "개");
	}

	public static void printError(String message) {
		System.out.println("[ERROR] " + message);
	}

	private static void printProfitRate(double profitRate) {
		String message = "총 수익률은 " + profitRate + "입니다.";
		if (profitRate < 1) {
			message += "(기준이 1이기 때문에 결과적으로 손해라는 의미임)";
		}
		System.out.println(message);
	}
}
