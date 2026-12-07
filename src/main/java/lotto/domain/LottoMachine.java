package lotto.domain;

import java.util.List;

public class LottoMachine {

    private final Lottos lottos;

    public LottoMachine(Money money, LottosGenerator generator) {
        this.lottos = generator.generate(money);
    }

    public LottoResult resultOf(WinningLotto winningLotto) {
        return new LottoResult(lottos.match(winningLotto), Lotto.PRICE.multiplyBy(lottos.size()));
    }

    public List<Lotto> getLottos() {
        return lottos.getLottos();
    }
}
