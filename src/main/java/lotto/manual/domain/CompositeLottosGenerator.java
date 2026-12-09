package lotto.manual.domain;

import java.util.ArrayList;
import java.util.List;

public final class CompositeLottosGenerator implements LottosGenerator {

    private final List<LottosGenerator> generators;

    public CompositeLottosGenerator(List<LottosGenerator> generators) {
        this.generators = List.copyOf(generators);
    }

    @Override
    public Lottos generate(Money money) {
        Money remaining = money;
        List<Lotto> lottos = new ArrayList<>();
        for (LottosGenerator generator : generators) {
            Lottos generated = generator.generate(remaining);
            remaining = remaining.subtract(generated.totalPrice());
            generated.forEach(lottos::add);
        }
        return new Lottos(lottos);
    }
}
