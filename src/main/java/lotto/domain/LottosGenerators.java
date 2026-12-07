package lotto.domain;

import java.util.List;

public class LottosGenerators implements LottosGenerator {

    private final List<LottosGenerator> generators;

    public LottosGenerators(List<LottosGenerator> generators) {
        this.generators = List.copyOf(generators);
    }

    @Override
    public Lottos generate(Money money) {
        Lottos generated = new Lottos(List.of());
        Money remaining = money;
        for (LottosGenerator generator : generators) {
            Lottos each = generator.generate(remaining);
            generated = generated.add(each);
            remaining = remaining.minus(Lotto.PRICE.multiplyBy(each.size()));
        }
        return generated;
    }
}
