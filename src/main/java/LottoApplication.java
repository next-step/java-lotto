import domain.lotto.Lotto;
import domain.lotto.LottoNumber;
import domain.lotto.LottoResult;
import domain.lotto.Lottos;
import domain.lotto.Money;
import domain.lotto.PurchaseCount;
import domain.lotto.WinningLotto;
import view.InputView;
import view.ResultView;

public class LottoApplication {

	public static void main(String[] args) {
		Money money = new Money(InputView.inputMoney());
		PurchaseCount purchaseCount = new PurchaseCount(money.lottoCount(), InputView.inputManualCount());
		Lottos lottos = Lottos.manual(InputView.inputManualNumbers(purchaseCount.manualCount()))
			.addAuto(purchaseCount.autoCount());
		ResultView.printLottos(lottos, purchaseCount);

		Lotto lotto = new Lotto(InputView.inputWinningNumbers());
		LottoNumber bonusNumber = LottoNumber.of(InputView.inputBonusNumber());
		WinningLotto winningLotto = new WinningLotto(lotto, bonusNumber);
		LottoResult result = lottos.result(winningLotto);
		ResultView.printResult(result, money);
	}
}
