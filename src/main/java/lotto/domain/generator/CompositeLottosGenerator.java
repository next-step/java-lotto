package lotto.domain.generator;

import lotto.domain.Lotto;
import lotto.domain.Money;

import java.util.ArrayList;
import java.util.List;

public class CompositeLottosGenerator implements LottosGenerator {

    private final List<LottosGenerator> generators;

    public CompositeLottosGenerator(LottosGenerator... generators) {
        this.generators = List.of(generators);
    }

    @Override
    public List<Lotto> generate(Money money) {
        List<Lotto> lottos = new ArrayList<>();
        Money remaining = money;
        for (LottosGenerator generator : generators) {
            List<Lotto> generated = generator.generate(remaining);
            lottos.addAll(generated);
            remaining = remaining.minus(Lotto.PRICE.times(generated.size()));
        }
        return lottos;
    }
}
