package domain;

import java.util.List;

public class CompositeLottosGenerator implements LottosGenerator {

    private final List<LottosGenerator> generators;

    private CompositeLottosGenerator(LottosGenerator... generators) {
        this.generators = List.of(generators);
    }

    public static LottosGenerator manualFirst(ManualLottosGenerator manual, AutoLottosGenerator auto) {
        return new CompositeLottosGenerator(manual, auto);
    }

    @Override
    public Lottos generate(Money money) {
        Lottos total = new Lottos(List.of());
        Money remaining = money;
        for (LottosGenerator generator : generators) {
            Lottos generated = generator.generate(remaining);
            total = total.merge(generated);
            remaining = remaining.spend(Money.priceOf(new LottoCount(generated.size())));
        }
        return total;
    }
}