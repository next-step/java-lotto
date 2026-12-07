package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class AutoLottosGenerator implements LottosGenerator {

    @Override
    public Lottos generate(Money money) {
        int count = money.divideBy(Lotto.PRICE);
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(Lotto.createAuto());
        }
        return new Lottos(lottos);
    }
}
