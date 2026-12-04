package lotto.domain.generator;

import lotto.domain.Lotto;
import lotto.domain.Money;

import java.util.List;

public class ManualLottosGenerator implements LottosGenerator {

    private final List<Lotto> manualLottos;

    public ManualLottosGenerator(List<Lotto> manualLottos) {
        this.manualLottos = List.copyOf(manualLottos);
    }

    @Override
    public List<Lotto> generate(Money money) {
        validateAffordable(money);
        return manualLottos;
    }

    private void validateAffordable(Money money) {
        if (money.isLessThan(Lotto.PRICE.times(manualLottos.size()))) {
            throw new RuntimeException("수동 구매 비용이 구입 금액보다 클 수 없습니다.");
        }
    }
}
