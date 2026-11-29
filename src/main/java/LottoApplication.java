import domain.lotto.Lotto;
import domain.lotto.LottoResult;
import domain.lotto.Lottos;
import view.InputView;
import view.ResultView;

public class LottoApplication {

	public static void main(String[] args) {
		int money = InputView.inputMoney();
		Lottos lottos = new Lottos(money);
		ResultView.printLottos(lottos);

		Lotto winningLotto = new Lotto(InputView.inputWinningNumbers());
		LottoResult result = lottos.result(winningLotto);
		ResultView.printResult(result, money);
	}
}

