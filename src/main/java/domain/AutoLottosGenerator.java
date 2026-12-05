package domain;

import java.util.ArrayList;
import java.util.List;

public class AutoLottosGenerator implements LottosGenerator {

    @Override
    public Lottos generate(Money money) {
        LottoCount count = money.ticketCount();
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count.value(); i++) {
            lottos.add(new Lotto());
        }
        return new Lottos(lottos);
    }
}