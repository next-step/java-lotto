package lotto.domain.generator;

import lotto.domain.Lotto;
import lotto.domain.Money;

import java.util.List;

public interface LottosGenerator {

    List<Lotto> generate(Money money);
}
