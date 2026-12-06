import domain.lotto.Lotto;
import domain.lotto.LottoNumber;
import domain.lotto.LottoResult;
import domain.lotto.Lottos;
import domain.lotto.Money;
import domain.lotto.WinningLotto;
import view.InputView;
import view.ResultView;

public class LottoApplication {

	public static void main(String[] args) {
		Money money = new Money(InputView.inputMoney());
		Lottos lottos = new Lottos(money);
		ResultView.printLottos(lottos);

		Lotto lotto = new Lotto(InputView.inputWinningNumbers());
		LottoNumber bonusNumber = LottoNumber.of(InputView.inputBonusNumber());
		WinningLotto winningLotto = new WinningLotto(lotto, bonusNumber);
		LottoResult result = lottos.result(winningLotto);
		ResultView.printResult(result, money);
	}
}
