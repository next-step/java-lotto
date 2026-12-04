package domain;

import java.util.List;

public class ManualLottosGenerator implements LottosGenerator {

    private final Lottos lottos;

    public ManualLottosGenerator(List<String> manualNumbers) {
        this.lottos = new Lottos(manualNumbers.stream()
                .map(Lotto::new)
                .toList());
    }

    @Override
    public Lottos generate(Money money) {
        return lottos;
    }
}