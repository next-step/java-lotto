package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {
    private static final Money LOTTO_PRICE = new Money(1000);
    private final Lottos lottos;

    public LottoMachine(Money money) {
        if (isMoneyUnderPrice(money)) {
            throw new IllegalArgumentException("구입 금액은 " + LOTTO_PRICE + "원 이상이어야 합니다: " + money);
        }

        this.lottos = issue(calculateNumberOfLotto(money));
    }



    public LottoResult resultOf(Lotto winningLotto, LottoNumber bonusBallNumber) {
        return new LottoResult(lottos.match(winningLotto, bonusBallNumber), purchaseAmount());
    }

    public List<Lotto> getLottos() {
        return lottos.getLottos();
    }

    private static Lottos issue(int count) {
        List<Lotto> issued = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            issued.add(Lotto.createAuto());
        }
        return new Lottos(issued);
    }

    private Money purchaseAmount() {
        return LOTTO_PRICE.multiplyBy(lottos.size());
    }

    private int calculateNumberOfLotto(Money money) {
        return money.divideBy(LOTTO_PRICE);
    }

    private boolean isMoneyUnderPrice(Money money) {
        return money.isLessThan(LOTTO_PRICE);
    }
}
