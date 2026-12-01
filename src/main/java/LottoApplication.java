import domain.lotto.Lotto;
import domain.lotto.LottoNumber;
import domain.lotto.LottoResult;
import domain.lotto.Lottos;
import domain.lotto.WinningLotto;
import view.InputView;
import view.ResultView;

public class LottoApplication {

	public static void main(String[] args) {
		int money = InputView.inputMoney();
		Lottos lottos = new Lottos(money);
		ResultView.printLottos(lottos);

		Lotto lotto = new Lotto(InputView.inputWinningNumbers());
		LottoNumber bonusNumber = new LottoNumber(InputView.inputBonusNumber());
		WinningLotto winningLotto = new WinningLotto(lotto, bonusNumber);
		LottoResult result = lottos.result(winningLotto);
		ResultView.printResult(result, money);
	}
}
