import java.util.function.Supplier;

import domain.lotto.Lotto;
import domain.lotto.LottoResult;
import domain.lotto.Lottos;
import domain.lotto.Money;
import domain.lotto.PurchaseCount;
import domain.lotto.WinningLotto;
import view.InputView;
import view.ResultView;

public class LottoApplication {

	public static void main(String[] args) {
		Money money = retry(() -> new Money(InputView.inputMoney()));
		PurchaseCount purchaseCount = retry(() -> new PurchaseCount(money.lottoCount(), InputView.inputManualCount()));
		Lottos lottos = retry(() -> Lottos.manual(InputView.inputManualNumbers(purchaseCount.manualCount())))
			.addAuto(purchaseCount.autoCount());
		ResultView.printLottos(lottos, purchaseCount);

		Lotto lotto = retry(() -> new Lotto(InputView.inputWinningNumbers()));
		WinningLotto winningLotto = retry(() -> new WinningLotto(lotto, InputView.inputBonusNumber()));
		LottoResult result = lottos.result(winningLotto);
		ResultView.printResult(result, money);
	}

	private static <T> T retry(Supplier<T> input) {
		try {
			return input.get();
		} catch (NumberFormatException exception) {
			ResultView.printError("숫자를 입력해 주세요.");
			return retry(input);
		} catch (IllegalArgumentException exception) {
			ResultView.printError(exception.getMessage());
			return retry(input);
		}
	}
}
