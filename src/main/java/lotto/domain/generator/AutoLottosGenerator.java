package lotto.domain.generator;

import lotto.domain.Lotto;
import lotto.domain.LottoNumberGenerator;
import lotto.domain.Money;

import java.util.List;
import java.util.stream.Stream;

public class AutoLottosGenerator implements LottosGenerator {

    private final LottoNumberGenerator numberGenerator = new LottoNumberGenerator();

    @Override
    public List<Lotto> generate(Money money) {
        int count = (int) money.divide(Lotto.PRICE);
        return Stream.generate(() -> new Lotto(numberGenerator.generate()))
                .limit(count)
                .toList();
    }
}
