package lotto.manual.domain;

import java.util.List;

public final class ManualLottosGenerator implements LottosGenerator {

    private final Lottos lottos;

    public ManualLottosGenerator(List<Lotto> lottos) {
        this.lottos = new Lottos(lottos);
    }

    @Override
    public Lottos generate(Money money) {
        money.validateManualLottoCount(lottos.count());
        return lottos;
    }
}
