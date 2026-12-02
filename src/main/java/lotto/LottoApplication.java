package lotto;

import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.RandomLottoGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoApplication {

    public static void main(String[] args) {
        PurchaseAmount purchaseAmount = new PurchaseAmount(InputView.readPurchaseAmount());
        Lottos lottos = new Lottos(purchaseAmount, new RandomLottoGenerator());
        OutputView.printLottos(lottos.getLottos());

        Lotto winningLotto = new Lotto(InputView.readWinningNumbers());
        LottoNumber bonusBall = new LottoNumber(InputView.readBonusBall(winningLotto));
        LottoResult result = lottos.getResult(winningLotto, bonusBall);
        OutputView.printResult(result, purchaseAmount);
    }
}
