package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {

    private final PurchaseCount purchaseCount;
    private final Lottos lottos;

    public LottoMachine(PurchaseCount purchaseCount) {
        this.purchaseCount = purchaseCount;
        this.lottos = issue(purchaseCount.getCount());
    }

    public LottoResult resultOf(WinningLotto winningLotto) {
        return new LottoResult(lottos.match(winningLotto), purchaseCount.money());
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
}
