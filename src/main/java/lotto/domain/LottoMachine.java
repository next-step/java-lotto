package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {
    private static final Money LOTTO_PRICE = new Money(1000);
    private final List<Lotto> lottos;

    public LottoMachine(Money money) {
        if (isMoneyUnderPrice(money)) {
            throw new IllegalArgumentException("구입 금액은 " + LOTTO_PRICE + "원 이상이어야 합니다: " + money);
        }

        this.lottos = new ArrayList<>();
        int numberOfLotto = calculateNumberOfLotto(money);
        for (int i = 0; i < numberOfLotto; i++) {
            this.lottos.add(Lotto.create());
        }
    }

    public LottoResult resultOf(Lotto winningLotto) {
        return new LottoResult(lottos, winningLotto, purchaseAmount());
    }

    public List<Lotto> getLottos() {
        return List.copyOf(lottos);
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
